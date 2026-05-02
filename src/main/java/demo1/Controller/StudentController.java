package demo1.Controller;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Example;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import demo1.ResponseStructure;
import demo1.SpringBootProject1Application;
import demo1.SpringRepository.StudentRepository;
import demo1.dto.StudentDto;
import demo1.exceptionHandling.InvalidID;
import demo1.pojo.Student;
import demo1.service.StudentService;

@RestController
public class StudentController {

//	@Autowired
//	private StudentRepository repository;

	@Autowired
	private StudentService service;

	@PostMapping("/save")
	public ResponseEntity<ResponseStructure<Student>> save(@RequestBody StudentDto studentDto) {
		Student student2 = service.save(studentDto).orElseThrow(() -> new RuntimeException("Data not saved"));
		ResponseStructure<Student> resp = new ResponseStructure<Student>();
		resp.setStatuscode(201);
		resp.setMsg("Successful");
		resp.setData(student2);
		resp.setDateTime(LocalDateTime.now());
		return new ResponseEntity<>(resp, HttpStatus.OK);
	}

	@GetMapping("/getone")
	public ResponseEntity<String> fetchone(@RequestParam int id) throws InvalidID {
		Student student = service.findOne(id).orElseThrow(() -> new InvalidID("Invalid id"));
		String msg = " welcome " + student.getName();
		return new ResponseEntity<String>(msg, HttpStatus.OK);

	}

//	@GetMapping("/getallbyage")
//	public List<Student> getAllbyAge(@RequestParam int age) {
//		return repository.getAllByAge(age);
//	}
//
//	@GetMapping("/getallbyname")
//	public List<Student> getAllbyName(@RequestParam String name) {
//		return repository.getAllByName(name);
//	}
//
//	@GetMapping("/getallbyage")
//	public List<Student> getAllbyAgeGreaterThanEqual(@RequestParam int age) {
//		return repository.getAllByAgeGreaterThanEqual(age);
//	}

//	@PostMapping("/queryby")
//	public List<Student> dynamicip(@RequestBody Student student) {
//		Example<Student> user = Example.of(student);
//		return repository.findAll(user);
//	}
//
//	@PostMapping("/customsave")
//	public String customsave(@RequestParam int id, @RequestParam String name, @RequestParam int age) {
//		repository.customsave(id, name, age);
//		return "saved!!";
//	}
//
//	@PutMapping("/update")
//	public String customupdate(@RequestParam int id, @RequestParam String name) {
//		int update = repository.customupdate(id, name);
//		if (update != 0) 
//			return "Updated";
//		 else 
//			return "not updated";		
//	}

//	@Autowired
//	private StudentService service;
//
//	@ExceptionHandler(value = Exception.class)
//	public String handledexception(Exception e) {
//		return e.getMessage() + " exception handled ";
//	}
//
//	@ExceptionHandler
//	public String handleInvalidID(InvalidID ex) {
//		return ex.getMessage();
//	}

//	@GetMapping("/getone")
//	public String fetchone(@RequestParam int id) throws InvalidID {
//	Student student=service.findOne(id).orElseThrow(()->new InvalidID("Invalid id"));
//	return "welcome " + student.getName();
//	}

//	@PostMapping("/save")
//	public Student save1(@RequestBody StudentDto studentdto) {
//		return service.save(studentdto).orElseThrow(() -> new RuntimeException("data not saved"));
//	}

//	@GetMapping("/profile")
//	public String profile() {
//		return "Welcome to Profile page";
//	}
//
//	@GetMapping("/setting")
//	public String setting() {
//		return "Welcome to settings page";
//	}

	// Requestparam is used to read query paramaters
//	@GetMapping("/getone")
//	public Student fetchone(@RequestParam int id) {
//		Student student=repository.findById(id).orElseThrow(()->new RuntimeException("Invalid ID"));
//		return student;	
//		
//	}

	// Pathvariable extracts the value from url path
//	@GetMapping("/getone/{id}")
//	public Student fetchone(@PathVariable int id) {
//		Student student=repository.findById(id).orElseThrow(()->new RuntimeException("Invalid ID"));
//		return student;	
//		
//	}
//	
//	@GetMapping("/getall")
//	public List<Student> fetchAll() {
//		List<Student> list=repository.findAll();
//		return list;
//	}

}
