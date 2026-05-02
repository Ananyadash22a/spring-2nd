package demo1.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import demo1.SpringRepository.StudentRepository;
import demo1.dto.StudentDto;
import demo1.pojo.Student;

@Service
public class StudentServiceLayer implements StudentService {

	@Autowired
	private StudentRepository repository;

	
	public Student convertdto(StudentDto studentDto) {
		Student student=new Student();
		student.setId(studentDto.getId());
		student.setName(studentDto.getName());
		student.setAge(studentDto.getAge());
		
		return student;
	}
	
	
	@Override
	public Optional save(StudentDto studentDto) {
			Student st=repository.save(convertdto(studentDto));
			return Optional.ofNullable(st);
			//this code is responsible to save data in db
	}


	@Override
	public Optional<Student> findOne(int id) {
		return repository.findById(id);
	}

}
