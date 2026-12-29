package exam;
import java.util.*;
import java.util.concurrent.*;
import static exam.Api.*;
public class AssessmentService {
    static Store attempts;
    static Map<String,Object> safeAttempt(Map<String,Object> a){
        var safe=new LinkedHashMap<>(a);safe.remove("facultyId");
        safe.put("questions",list(a.get("questions")).stream().map(x->{var q=new LinkedHashMap<>(obj(x));q.remove("correctIndex");q.remove("rubric");return q;}).toList());
        return safe;
    }
    static Map<String,Object> find(String studentId,String examId){
        return attempts.rows.stream().filter(a->str(a,"studentId").equals(studentId)&&str(a,"examId").equals(examId)).findFirst().orElse(null);
    }
    static Map<String,Object> finalizeAttempt(Map<String,Object> a,String reason){
        if(str(a,"state").equals("SUBMITTED"))return safeAttempt(a);
        var answers=obj(a.get("answers"));int objective=0,correct=0,incorrect=0,unanswered=0,objectiveMax=0;
        List<Object> programming=new ArrayList<>();
        for(Object item:list(a.get("questions"))){
            var q=obj(item);String qid=str(q,"id"),answer=str(answers,qid);int marks=(int)num(q,"marks");
            if(str(q,"type").equals("MCQ")){
                objectiveMax+=marks;
                if(answer.isEmpty())unanswered++;
                else if(answer.equals(str(q,"correctIndex"))){objective+=marks;correct++;}
                else incorrect++;
            }else{programming.add(map("questionId",qid,"question",q.get("text"),"answer",answer,"rubric",q.get("rubric"),"maxMarks",marks,"grade",answer.isBlank()?0:null,"feedback",answer.isBlank()?"No answer provided":""));}
        }
        Map<String,Object> r=map("id",a.get("id"),"examId",a.get("examId"),"examTitle",a.get("examTitle"),"facultyId",a.get("facultyId"),"studentId",a.get("studentId"),"studentName",a.get("studentName"),"objectiveScore",objective,"objectiveMax",objectiveMax,"correct",correct,"incorrect",incorrect,"unanswered",unanswered,"totalMarks",a.get("totalMarks"),"programming",programming,"submittedAt",now(),"submissionReason",reason);
        var saved=call(RESULTS,"POST","/internal/results",r);
        a.put("state","SUBMITTED");a.put("submittedAt",now());a.put("result",saved);attempts.save();return safeAttempt(a);
    }
    public static void init()throws Exception{
        attempts=new Store("attempts");
        ScheduledExecutorService sweeper=Executors.newSingleThreadScheduledExecutor();
        sweeper.scheduleWithFixedDelay(()->{synchronized(attempts){for(var a:attempts.rows){if(str(a,"state").equals("IN_PROGRESS")&&now()>=num(a,"deadline"))try{finalizeAttempt(a,"TIME_EXPIRED");}catch(Exception x){System.err.println("Will retry automatic submission: "+x.getMessage());}}}},1,2,TimeUnit.SECONDS);
        server("AssessmentService",ASSESSMENT,(e,m,p)->{
            var u=user(e,"STUDENT");String uid=str(u,"id");
            synchronized(attempts){
                if(p.equals("/api/attempts")&&m.equals("GET"))return attempts.rows.stream().filter(a->str(a,"studentId").equals(uid)).map(a->map("id",a.get("id"),"examId",a.get("examId"),"state",a.get("state"),"deadline",a.get("deadline"))).toList();
                if(p.equals("/api/attempts/start")&&m.equals("POST")){
                    String examId=required(body(e),"examId",100);var previous=find(uid,examId);
                    if(previous!=null){if(str(previous,"state").equals("IN_PROGRESS")&&now()>=num(previous,"deadline"))return finalizeAttempt(previous,"TIME_EXPIRED");return safeAttempt(previous);}
                    var exam=obj(call(EXAMS,"GET","/internal/exams/"+examId,null));long t=now();
                    if(t<num(exam,"opensAt"))throw fail(409,"Exam has not opened yet.");
                    if(t>=num(exam,"closesAt"))throw fail(409,"Exam has closed.");
                    var a=map("id",id(),"studentId",uid,"studentName",u.get("name"),"examId",examId,"examTitle",exam.get("title"),"facultyId",exam.get("createdBy"),"totalMarks",exam.get("totalMarks"),"questions",exam.get("questions"),"answers",map(),"startedAt",t,"deadline",Math.min(t+num(exam,"durationMinutes")*60000L,num(exam,"closesAt")),"state","IN_PROGRESS");
                    attempts.rows.add(a);attempts.save();return safeAttempt(a);
                }
                if(p.startsWith("/api/attempts/")){
                    String[] parts=p.split("/");if(parts.length<4||parts.length>5)throw fail(404,"Endpoint not found");
                    var a=attempts.get(parts[3]);if(!uid.equals(str(a,"studentId")))throw fail(403,"Not your attempt");
                    if(str(a,"state").equals("IN_PROGRESS")&&now()>=num(a,"deadline"))return finalizeAttempt(a,"TIME_EXPIRED");
                    if(m.equals("GET")&&parts.length==4)return safeAttempt(a);
                    if(parts.length==5&&parts[4].equals("answer")&&m.equals("PUT")){
                        if(!str(a,"state").equals("IN_PROGRESS"))throw fail(409,"Exam already submitted");
                        var b=body(e);String qid=required(b,"questionId",100),answer=str(b,"answer");
                        var q=list(a.get("questions")).stream().map(Api::obj).filter(x->qid.equals(str(x,"id"))).findFirst().orElseThrow(()->fail(404,"Question not in this exam"));
                        if(str(q,"type").equals("MCQ")&&!answer.matches("[0-3]?"))throw fail(400,"Choose one option");
                        if(answer.length()>20000)throw fail(400,"Answer too long");
                        obj(a.get("answers")).put(qid,answer);attempts.save();return map("saved",true);
                    }
                    if(parts.length==5&&parts[4].equals("submit")&&m.equals("POST"))return finalizeAttempt(a,"STUDENT_SUBMITTED");
                }
            }
            throw fail(404,"Endpoint not found");
        });
    }
}
