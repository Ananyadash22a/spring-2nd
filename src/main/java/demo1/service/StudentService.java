package demo1.service;

import java.util.Optional;

import demo1.dto.StudentDto;
import demo1.pojo.Student;
//import demo1.pojo.Student;

public interface StudentService {
	//Student save(Student student);
	Optional <Student> save(StudentDto studentDto);
	
	Optional<Student> findOne(int id);
}
