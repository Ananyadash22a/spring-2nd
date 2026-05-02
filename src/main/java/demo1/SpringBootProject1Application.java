package demo1;

import java.util.ArrayList;
import java.util.List;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.data.domain.Sort;

import demo1.SpringRepository.StudentRepository;
import demo1.pojo.Student;

@SpringBootApplication
public class SpringBootProject1Application {

	public static void main(String[] args) {
		ConfigurableApplicationContext context = SpringApplication.run(SpringBootProject1Application.class, args);
		System.out.println("Application Started");

		StudentRepository repository = context.getBean(StudentRepository.class);

		Student st1 = new Student();
		st1.setId(104);
		st1.setName("shiva");
		st1.setAge(21);

		Student st2 = new Student();
		st2.setId(105);
		st2.setName("shatyam");
		st2.setAge(22);

		Student st3 = new Student();
		st3.setId(106);
		st3.setName("Gyana");
		st3.setAge(22);

//		Student save = repository.save(st);
//		if (save != null) {
//			System.out.println("Data saved");
//		}

//		List<Student> list=new ArrayList<>();
//		list.add(st1);
//		list.add(st2);
//		list.add(st3);
//		
//		List<Student> saveAll=repository.saveAll(list);
//		if (saveAll != null) {
//			System.out.println("Data Saved");
//		}
		
//		Student student=repository.findById(101)
//						.orElseThrow(()-> new RuntimeException("Invalid ID"));
//		System.out.println(student.getName());

		// int id=102;
//		Student student= repository.findById(101)
//		.orElseThrow(()-> new RuntimeException("Invalid ID"));
//		//repository.deleteById(id);
//		repository.delete(student);
//		System.out.println("deleted");

		// Update record
//		Student st = repository.findById(103).orElseThrow(() -> new RuntimeException("Invalid ID"));
//		st.setName("Abinash");
//
//		Student update = repository.save(st);
//		if (update != null) {
//			System.out.println("Data Updated ");
//		} else {
//			System.out.println("Data is not updated");
//		}
		
		
		// Fetching
//		List<Student> list=repository.findAll();
//		for (Student student : list) {
//			System.out.println(student.getId()+" "+student.getName()+" "+student.getAge());
//			
//		}

		
		// Sorting in order
//		List<Student> asc=repository.findAll(Sort.by("age").descending());
//		for (Student student : asc) {
//			System.out.println(student.getName()+" "+student.getAge());
//		}
		
		
		// Sorting name and Age
//		List<Student> desc = repository.findAll(Sort.by("name").and(Sort.by("age")).ascending());
//		for (Student student : desc) {
//			System.out.println(student.getName() + " " + student.getAge());
//		}

	}

}
