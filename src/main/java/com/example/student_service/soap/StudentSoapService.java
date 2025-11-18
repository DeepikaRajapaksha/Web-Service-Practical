package com.example.student_service.soap;

import jakarta.jws.WebService;
import jakarta.jws.WebMethod;
import com.example.student_service.model.Student;
import java.util.*;

@WebService
public class StudentSoapService {
    private static Map<String, Student> students = new HashMap<>();

    static {
        students.put("S1001", new Student("S1001", "Dinithi", "IT", 3.7));
        students.put("S1002", new Student("S1002", "Kasun", "CS", 3.5));
    }

    @WebMethod
    public Student getStudentById(String id) {
        return students.get(id);
    }
}
