package com.campusflow.monolith;
import org.junit.jupiter.api.Test;import org.springframework.boot.test.context.SpringBootTest;import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;import org.springframework.beans.factory.annotation.Autowired;import org.springframework.test.web.servlet.MockMvc;import com.fasterxml.jackson.databind.ObjectMapper;import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
@SpringBootTest @AutoConfigureMockMvc class StudentApiTest{
 @Autowired MockMvc mvc; @Autowired ObjectMapper json;
 @Test void crudAndValidation() throws Exception {
 String body="""
{"studentName":"Lab Student","department":"CSE","email":"api-test@example.test","marks":88,"rollNumber":"CSE-999","gender":"Other"}
 """;
 String created=mvc.perform(post("/students").contentType("application/json").content(body)).andExpect(status().isCreated()).andReturn().getResponse().getContentAsString();
 long id=json.readTree(created).get("studentId").asLong();
 mvc.perform(get("/students/"+id)).andExpect(status().isOk()).andExpect(jsonPath("$.studentName").value("Lab Student"));
 mvc.perform(put("/students/"+id).contentType("application/json").content(body.replace("88","91"))).andExpect(status().isOk()).andExpect(jsonPath("$.marks").value(91));
 mvc.perform(post("/students").contentType("application/json").content(body)).andExpect(status().isConflict());
 mvc.perform(post("/students").contentType("application/json").content("{}")).andExpect(status().isBadRequest());
 mvc.perform(delete("/students/"+id)).andExpect(status().isNoContent());mvc.perform(get("/students/"+id)).andExpect(status().isNotFound());
 }
}
