package exam;
import java.util.*;
import static exam.Api.*;
public class QuestionService {
    static Store bank;
    static Map<String,Object> validate(Map<String,Object> b,String qid){
        String type=required(b,"type",20);
        if(!List.of("MCQ","PROGRAMMING").contains(type))throw fail(400,"Invalid question type");
        var row=map("id",qid,"type",type,"subject",required(b,"subject",80),"text",required(b,"text",3000),"marks",integer(b,"marks",1,100));
        if(type.equals("MCQ")){
            var opts=list(b.get("options"));if(opts.size()!=4)throw fail(400,"Four options required");
            List<String> options=new ArrayList<>();for(Object o:opts){String v=String.valueOf(o).trim();if(v.isEmpty()||v.length()>400)throw fail(400,"Provide four valid options");options.add(v);}
            if(new HashSet<>(options).size()!=4)throw fail(400,"Options must be different");
            row.put("options",options);row.put("correctIndex",integer(b,"correctIndex",0,3));
        }else{row.put("rubric",required(b,"rubric",3000));row.put("options",List.of());}
        return row;
    }
    public static void init()throws Exception{
        bank=new Store("questions");
        if(bank.rows.isEmpty()){bank.rows.addAll(Seed.questions());bank.save();}
        server("QuestionService",QUESTIONS,(e,m,p)->{
            if(p.equals("/internal/questions")&&m.equals("POST")){
                internal(e);var ids=list(body(e).get("ids"));synchronized(bank){return ids.stream().map(x->bank.get(x.toString())).toList();}
            }
            if(p.equals("/internal/demo-ids")&&m.equals("GET")){internal(e);synchronized(bank){return bank.rows.stream().filter(q->str(q,"id").startsWith("demo-")).map(q->q.get("id")).toList();}}
            user(e,"FACULTY","ADMIN");
            synchronized(bank){
                if(p.equals("/api/questions")&&m.equals("GET"))return bank.snapshot();
                if(p.equals("/api/questions")&&m.equals("POST")){var q=validate(body(e),id());bank.rows.add(q);bank.save();return q;}
                if(p.startsWith("/api/questions/")){String qid=p.substring("/api/questions/".length());var old=bank.get(qid);
                    if(m.equals("PUT")){var q=validate(body(e),qid);bank.rows.set(bank.rows.indexOf(old),q);bank.save();return q;}
                    if(m.equals("DELETE")){bank.rows.remove(old);bank.save();return map("message","Question deleted; existing exams retain snapshots");}}
            }
            throw fail(404,"Endpoint not found");
        });
    }
}
