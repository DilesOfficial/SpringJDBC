package com.dilusha.SpringJDBC;

import com.dilusha.SpringJDBC.model.Student;
import com.dilusha.SpringJDBC.service.StudentService;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

import java.util.List;

@SpringBootApplication
public class SpringJdbcApplication {

	public static void main(String[] args) {
		ApplicationContext context = SpringApplication.run(SpringJdbcApplication.class, args);

        Student student = context.getBean(Student.class);
        student.setRollNo(100);
        student.setName("Dilusha");
        student.setMark(91);

        StudentService studentService = context.getBean(StudentService.class);
        studentService.addStudent(student);

        List<Student> students = studentService.getStudents();
        System.out.println(students);
	}
}
