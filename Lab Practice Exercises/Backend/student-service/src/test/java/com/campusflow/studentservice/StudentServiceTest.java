package com.campusflow.studentservice;
import org.junit.jupiter.api.Test;import org.junit.jupiter.api.extension.ExtendWith;import org.mockito.*;import org.mockito.junit.jupiter.MockitoExtension;import java.util.*;import static org.junit.jupiter.api.Assertions.*;import static org.mockito.Mockito.*;
@ExtendWith(MockitoExtension.class) class StudentServiceTest {
 @Mock StudentRepository repository; @InjectMocks StudentService service;
 final StudentRequest request=new StudentRequest("Chetan","CSE","chetan@example.test",90,"CSE-001","Other");
 @Test void creates(){when(repository.findByEmailIgnoreCase(request.email())).thenReturn(Optional.empty());when(repository.save(any(Student.class))).thenAnswer(i->i.getArgument(0));assertEquals("Chetan",service.create(request).studentName);verify(repository).save(any());}
 @Test void retrieves(){Student student=new Student();student.studentId=1L;when(repository.findById(1L)).thenReturn(Optional.of(student));assertSame(student,service.get(1L));}
 @Test void notFound(){when(repository.findById(2L)).thenReturn(Optional.empty());assertThrows(StudentNotFoundException.class,()->service.get(2L));}
 @Test void deletes(){when(repository.findById(1L)).thenReturn(Optional.of(new Student()));service.delete(1L);verify(repository).deleteById(1L);}
 @Test void rejectsDuplicate(){when(repository.findByEmailIgnoreCase(request.email())).thenReturn(Optional.of(new Student()));assertThrows(DuplicateStudentException.class,()->service.create(request));verify(repository,never()).save(any());}
}