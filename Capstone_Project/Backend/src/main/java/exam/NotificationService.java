package exam;
import static exam.Api.*;
public class NotificationService{
    static Store messages;
    public static void init()throws Exception{
        messages=new Store("notifications");
        server("NotificationService",NOTIFY,(e,m,p)->{
            if(p.equals("/internal/notifications")&&m.equals("POST")){
                internal(e);var b=body(e);String key=required(b,"eventId",200);
                synchronized(messages){if(messages.rows.stream().noneMatch(r->str(r,"id").equals(key))){messages.rows.add(map("id",key,"recipient",required(b,"recipient",200),"message",required(b,"message",1000),"createdAt",now()));messages.save();}return map("message","Notification recorded");}
            }
            if(p.equals("/api/notifications")&&m.equals("GET")){
                var u=user(e);synchronized(messages){return messages.rows.stream().filter(r->str(r,"recipient").equals(str(u,"id"))||(str(r,"recipient").equals("ALL_STUDENTS")&&str(u,"role").equals("STUDENT"))).sorted((a,b)->Long.compare(num(b,"createdAt"),num(a,"createdAt"))).toList();}
            }
            throw fail(404,"Endpoint not found");
        });
    }
}
