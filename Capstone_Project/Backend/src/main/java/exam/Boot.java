package exam;
import org.springframework.boot.*;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.transaction.support.TransactionTemplate;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import jakarta.servlet.http.HttpServletRequest;
import java.util.*;

@SpringBootApplication
@RestController
public class Boot {
    static TransactionTemplate tx;
    public static void main(String[] args){SpringApplication.run(Boot.class,args);}
    public Boot(JdbcTemplate db,TransactionTemplate transactions)throws Exception{
        Api.jdbc=db;
        tx=transactions;
        AuthService.init();
        QuestionService.init();
        NotificationService.init();
        ExamService.init();
        ResultService.init();
        AssessmentService.init();
    }
    @GetMapping("/health")
    public Object health(){return Map.of("status","UP","modules",Api.routes.keySet());}
    @RequestMapping(value="/api/**",method={RequestMethod.GET,RequestMethod.POST,RequestMethod.PUT,RequestMethod.DELETE})
    public Object route(HttpServletRequest request,@RequestBody(required=false) Map<String,Object> data){
        return Api.dispatch(request.getMethod(),request.getRequestURI(),request.getHeader("Authorization"),data);
    }
    @ExceptionHandler(Api.Error.class)
    ResponseEntity<?> failure(Api.Error error){return ResponseEntity.status(error.status).body(Map.of("error",error.getMessage()));}
}
