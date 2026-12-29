package exam;
import java.util.*;
import static exam.Api.*;
public class ExamService {
    static Store exams;
    static Map<String,Object> summary(Map<String,Object> e){
        var r=new LinkedHashMap<>(e);r.remove("questions");return r;
    }
    static Map<String,Object> create(Map<String,Object> b,Map<String,Object> u){
        String title=required(b,"title",160);int duration=integer(b,"durationMinutes",1,240);
        long opens=num(b,"opensAt"),closes=num(b,"closesAt");
        if(closes<=opens||closes<=now()||closes-opens<duration*60000L)throw fail(400,"Choose a valid future closing time with enough time for the exam duration");
        var ids=list(b.get("questionIds"));
        if(ids.isEmpty()||ids.size()>200||new HashSet<>(ids).size()!=ids.size())throw fail(400,"Select 1–200 different questions");
        var questions=list(call(QUESTIONS,"POST","/internal/questions",map("ids",ids)));
        int total=questions.stream().mapToInt(q->(int)num(obj(q),"marks")).sum();
        var row=map("id",id(),"title",title,"durationMinutes",duration,"opensAt",opens,"closesAt",closes,"questionCount",questions.size(),"totalMarks",total,"createdBy",str(u,"id"),"facultyName",str(u,"name"),"questions",questions,"createdAt",now());
        exams.rows.add(row);exams.save();
        try{call(NOTIFY,"POST","/internal/notifications",map("eventId","exam-"+row.get("id"),"recipient","ALL_STUDENTS","message","New examination scheduled: "+title));}catch(Api.Error x){System.err.println("Exam saved; notification unavailable: "+x.getMessage());}
        return summary(row);
    }
    public static void init()throws Exception{
        exams=new Store("exams");
        server("ExamService",EXAMS,(e,m,p)->{
            if(p.startsWith("/internal/exams/")&&m.equals("GET")){internal(e);synchronized(exams){return exams.get(p.substring("/internal/exams/".length()));}}
            var u=user(e);String role=str(u,"role");
            synchronized(exams){
                if(p.equals("/api/exams")&&m.equals("GET"))return exams.rows.stream().map(ExamService::summary).toList();
                if(p.equals("/api/exams")&&m.equals("POST")){
                    if(!List.of("FACULTY","ADMIN").contains(role))throw fail(403,"Faculty or admin only");
                    return create(body(e),u);
                }
                if(p.equals("/api/exams/demo")&&m.equals("POST")){
                    if(!List.of("FACULTY","ADMIN").contains(role))throw fail(403,"Faculty or admin only");
                    long t=now();return create(map("title","Computer Science Fundamentals - 60 Question Demo","durationMinutes",60,"opensAt",t-60000,"closesAt",t+24*60*60*1000L,"questionIds",call(QUESTIONS,"GET","/internal/demo-ids",null)),u);
                }
            }
            throw fail(404,"Endpoint not found");
        });
    }
}
