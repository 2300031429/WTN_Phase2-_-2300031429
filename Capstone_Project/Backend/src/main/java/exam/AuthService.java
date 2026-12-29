package exam;

import java.security.*;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import static exam.Api.*;

public class AuthService {
    static Store users;
    static final Map<String,Map<String,Object>> sessions=new ConcurrentHashMap<>();
    static String hash(String password,String salt){
        try{byte[] b=SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256").generateSecret(new PBEKeySpec(password.toCharArray(),Base64.getDecoder().decode(salt),120000,256)).getEncoded();return Base64.getEncoder().encodeToString(b);}catch(Exception e){throw new IllegalStateException(e);}
    }
    static Map<String,Object> create(String name,String email,String password,String role){
        if(users.rows.stream().anyMatch(u->str(u,"email").equalsIgnoreCase(email)))throw fail(409,"Email already registered");
        if(!email.matches("[^@\\s]+@[^@\\s]+\\.[^@\\s]+"))throw fail(400,"Enter a valid email address");
        if(password.length()<8||password.length()>128)throw fail(400,"Password must have 8–128 characters");
        if(!List.of("ADMIN","FACULTY","STUDENT").contains(role))throw fail(400,"Invalid role");
        byte[] b=new byte[16];new SecureRandom().nextBytes(b);String salt=Base64.getEncoder().encodeToString(b);
        var row=map("id",id(),"name",name,"email",email.toLowerCase(Locale.ROOT),"role",role,"salt",salt,"passwordHash",hash(password,salt));users.rows.add(row);users.save();return publicUser(row);
    }
    static Map<String,Object> publicUser(Map<String,Object> u){return map("id",u.get("id"),"name",u.get("name"),"email",u.get("email"),"role",u.get("role"));}
    static Map<String,Object> session(Api.Request e){
        String t=token(e).substring(7);var s=sessions.get(t);
        if(s==null||num(s,"expiresAt")<=now()){sessions.remove(t);throw fail(401,"Session expired. Log in again.");}
        return obj(s.get("user"));
    }
    public static void init()throws Exception{
        users=new Store("users");
        if(users.rows.isEmpty()){create("System Admin","admin@exam.com","Admin123!","ADMIN");create("Demo Faculty","faculty@exam.com","Faculty123!","FACULTY");create("Demo Student","student@exam.com","Student123!","STUDENT");}
        server("AuthService",AUTH,(e,m,p)->{
            if(p.equals("/api/auth/login")&&m.equals("POST")){var b=body(e);String email=required(b,"email",150),password=required(b,"password",128);synchronized(users){
                var u=users.rows.stream().filter(r->str(r,"email").equalsIgnoreCase(email)).findFirst().orElseThrow(()->fail(401,"Invalid email or password"));
                if(!MessageDigest.isEqual(hash(password,str(u,"salt")).getBytes(),str(u,"passwordHash").getBytes()))throw fail(401,"Invalid email or password");
                String t=id()+id();var profile=publicUser(u);sessions.put(t,map("user",profile,"expiresAt",now()+12*60*60*1000L));return map("token",t,"user",profile);}}
            if(p.equals("/api/auth/me")&&m.equals("GET"))return session(e);
            if(p.equals("/api/auth/logout")&&m.equals("POST")){sessions.remove(token(e).substring(7));return map("message","Logged out");}
            if(p.equals("/api/auth/register")&&m.equals("POST")){var b=body(e);synchronized(users){return create(required(b,"name",100),required(b,"email",150),required(b,"password",128),"STUDENT");}}
            if(p.equals("/api/auth/users")){
                if(!str(session(e),"role").equals("ADMIN"))throw fail(403,"Admin only");
                synchronized(users){if(m.equals("GET"))return users.rows.stream().map(AuthService::publicUser).toList();
                if(m.equals("POST")){var b=body(e);return create(required(b,"name",100),required(b,"email",150),required(b,"password",128),required(b,"role",15));}}
            }
            throw fail(404,"Endpoint not found");
        });
    }
}
