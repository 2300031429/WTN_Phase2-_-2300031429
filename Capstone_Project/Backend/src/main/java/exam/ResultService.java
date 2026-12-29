package exam;
import java.util.*;
import static exam.Api.*;
public class ResultService {
    static Store results;
    static boolean owner(Map<String,Object> u,Map<String,Object> r){return str(u,"role").equals("ADMIN")||str(u,"id").equals(str(r,"facultyId"));}
    static Map<String,Object> studentView(Map<String,Object> r){var cp=new LinkedHashMap<>(r);cp.remove("programming");return cp;}
    static Map<String,Object> calculate(Map<String,Object> r){
        int objective=(int)num(r,"objectiveScore"),program=0,pending=0;
        for(Object o:list(r.get("programming"))){var p=obj(o);if(p.get("grade")==null)pending++;else program+=(int)num(p,"grade");}
        int score=objective+program,total=(int)num(r,"totalMarks");
        r.put("score",score);r.put("percentage",Math.round(score*1000.0/total)/10.0);r.put("pending",pending);r.put("status",pending>0?"PENDING REVIEW":"FINAL");return r;
    }
    static void notification(Map<String,Object> r,String key){
        try{call(NOTIFY,"POST","/internal/notifications",map("eventId",key,"recipient",r.get("studentId"),"message","Result available: "+r.get("examTitle")+" — "+r.get("score")+"/"+r.get("totalMarks")+" ("+r.get("status")+")"));}catch(Api.Error x){System.err.println("Result saved; notification unavailable");}
    }
    public static void init()throws Exception{
        results=new Store("results");
        server("ResultService",RESULTS,(e,m,p)->{
            if(p.equals("/internal/results")&&m.equals("POST")){
                internal(e);var b=body(e);synchronized(results){
                    var existing=results.rows.stream().filter(r->str(r,"id").equals(str(b,"id"))).findFirst();
                    if(existing.isPresent())return studentView(existing.get());
                    var r=calculate(b);results.rows.add(r);results.save();notification(r,"result-"+r.get("id"));return studentView(r);}
            }
            var u=user(e);String role=str(u,"role");
            synchronized(results){
                if(p.equals("/api/results")&&m.equals("GET")){
                    return role.equals("STUDENT")?results.rows.stream().filter(r->str(r,"studentId").equals(str(u,"id"))).map(ResultService::studentView).toList():results.rows.stream().filter(r->owner(u,r)).toList();
                }
                if(p.equals("/api/analytics")&&m.equals("GET")){
                    if(role.equals("STUDENT"))throw fail(403,"Faculty or admin only");
                    var data=results.rows.stream().filter(r->owner(u,r)).toList();
                    Map<String,List<Map<String,Object>>> groups=new LinkedHashMap<>();for(var r:data)groups.computeIfAbsent(str(r,"examId"),k->new ArrayList<>()).add(r);
                    List<Object> a=new ArrayList<>();
                    for(var group:groups.values()){
                        var first=group.get(0);var finals=group.stream().filter(r->num(r,"pending")==0).toList();
                        double avg=finals.stream().mapToDouble(r->Double.parseDouble(str(r,"percentage"))).average().orElse(0);
                        double high=finals.stream().mapToDouble(r->Double.parseDouble(str(r,"percentage"))).max().orElse(0);
                        long passed=finals.stream().filter(r->Double.parseDouble(str(r,"percentage"))>=40).count();
                        a.add(map("examId",first.get("examId"),"examTitle",first.get("examTitle"),"submissions",group.size(),"finalized",finals.size(),"pending",group.size()-finals.size(),"average",Math.round(avg*10)/10.0,"highest",high,"passed",passed,"passRate",finals.isEmpty()?0:Math.round(passed*1000.0/finals.size())/10.0));
                    }return a;
                }
                if(p.startsWith("/api/results/")&&p.endsWith("/grade")&&m.equals("POST")){
                    if(role.equals("STUDENT"))throw fail(403,"Faculty or admin only");
                    String id=p.split("/")[3];var r=results.get(id);if(!owner(u,r))throw fail(403,"Not your examination");
                    var b=body(e);String qid=required(b,"questionId",100);
                    var pr=list(r.get("programming")).stream().map(Api::obj).filter(x->str(x,"questionId").equals(qid)).findFirst().orElseThrow(()->fail(404,"Programming answer not found"));
                    pr.put("grade",integer(b,"grade",0,(int)num(pr,"maxMarks")));pr.put("feedback",str(b,"feedback"));calculate(r);results.save();
                    if(num(r,"pending")==0)notification(r,"final-"+id);return r;
                }
            }
            throw fail(404,"Endpoint not found");
        });
    }
}
