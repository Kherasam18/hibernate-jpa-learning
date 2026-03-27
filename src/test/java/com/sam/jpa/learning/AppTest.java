package com.sam.jpa.learning;

import com.sam.jpa.learning.entities.Student;
import org.junit.jupiter.api.Test;

import java.util.List;

public class AppTest {
    StudentService studentService = new StudentService();

    @Test
    void getStudentTest() {
    	Student student = studentService.getById(7);
    	System.out.println(student.getName());
        System.out.println(student.getCertificates().size());
    }

    @Test
    void getStudentByCollegeTest() {
        List<Student> studentByCollege = studentService.getStudentsByCriteria("Chitkara");
    	for(int i=0; i<studentByCollege.size(); i++){
            System.out.println(studentByCollege.get(i).getName());
        }
    }

    @Test
    void getStudentWithPaginationTest() {
        List<Student> studentWithPagination = studentService.getStudentWithPagination(1, 10);
        System.out.println(studentWithPagination.size());
    }
}
