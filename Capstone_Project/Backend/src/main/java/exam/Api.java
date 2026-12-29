package exam;

import java.util.*;
public final class Api {
    static final String AUTH="auth", QUESTIONS="questions", EXAMS="exams", ASSESSMENT="attempts", RESULTS="results", NOTIFY="notifications";
    public static Map<String,Object> map(Object... args){ Map<String,Object> m=new LinkedHashMap<>(); for(int i=0;i<args.length;i+=2)m.put(args[i].toString(),args[i+1]);return m;}
    @SuppressWarnings("unchecked") public static Map<String,Object> obj(Object o){if(!(o instanceof Map))throw fail(400,"Expected JSON object");return (Map<String,Object>)o;}
    @SuppressWarnings("unchecked") public static List<Object> list(Object o){if(!(o instanceof List))throw fail(400,"Expected JSON array");return (List<Object>)o;}
    public static String str(Map<String,Object> m,String k){Object o=m.get(k);return o==null?"":o.toString();}
    public static long num(Map<String,Object> m,String k){try{return Long.parseLong(str(m,k));}catch(Exception e){throw fail(400,k+" must be an integer");}}
    public static int integer(Map<String,Object> m,String k,int min,int max){long v=num(m,k);if(v<min||v>max)throw fail(400,k+" must be between "+min+" and "+max);return (int)v;}
    public static String required(Map<String,Object> m,String k,int max){String v=str(m,k).trim();if(v.isEmpty()||v.length()>max)throw fail(400,k+" is required (max "+max+" characters)");return v;}
    public static String id(){return UUID.randomUUID().toString();}
    public static long now(){return System.currentTimeMillis();}
    public static class Error extends RuntimeException{final int status; Error(int status,String msg){super(msg);this.status=status;}}
    public static Error fail(int status,String message){return new Error(status,message);}
    record Request(String bearer,Map<String,Object> data,boolean trusted){}
    interface Handler {Object handle(Request request,String method,String path);}
    static final Map<String,Handler> routes=new LinkedHashMap<>();
    static org.springframework.jdbc.core.JdbcTemplate jdbc;
    static void server(String name,String key,Handler handler){routes.put(key,handler);}
    static Map<String,Object> body(Request r){if(r.data()==null)throw fail(400,"Missing request body");return r.data();}
    static String token(Request r){
        String h=r.bearer();
        if(h==null||!h.startsWith("Bearer "))throw fail(401,"Please log in");
        return h;
    }
    static Map<String,Object> user(Request r,String... roles){
        var u=AuthService.session(r);
        if(roles.length>0&&!Arrays.asList(roles).contains(str(u,"role")))throw fail(403,"Permission denied");
        return u;
    }
    static void internal(Request r){if(!r.trusted())throw fail(403,"Internal only");}
    static Object call(String module,String method,String path,Map<String,Object> data){
        Object value=routes.get(module).handle(new Request(null,data,true),method,path);
        return Json.parse(Json.stringify(value));
    }
    static Object dispatch(String method,String path,String bearer,Map<String,Object> data){
        String key=path.split("/",4)[2];
        Handler handler=routes.get(key.equals("analytics")?RESULTS:key);
        if(handler==null)throw fail(404,"Unknown API");
        return handler.handle(new Request(bearer,data,false),method,path);
    }
    static final class Store {
        final String table;
        final List<Map<String,Object>> rows=new ArrayList<>();
        Store(String name){
            table="exam_"+name;
            jdbc.execute("CREATE TABLE IF NOT EXISTS "+table+" (id VARCHAR(100) PRIMARY KEY, payload JSON NOT NULL, seq BIGINT NOT NULL)");
            for(String raw:jdbc.queryForList("SELECT payload FROM "+table+" ORDER BY seq",String.class))
                rows.add(obj(Json.parse(raw)));
        }
        synchronized void save(){
            Boot.tx.executeWithoutResult(status->{
                jdbc.update("DELETE FROM "+table);
                int seq=0;
                for(var row:rows)jdbc.update("INSERT INTO "+table+" (id,payload,seq) VALUES (?,?,?)",row.get("id"),Json.stringify(row),seq++);
            });
        }
        public Map<String,Object> get(String id){return rows.stream().filter(r->str(r,"id").equals(id)).findFirst().orElseThrow(()->fail(404,"Record not found"));}
        public List<Map<String,Object>> snapshot(){return new ArrayList<>(rows);}
    }
}
