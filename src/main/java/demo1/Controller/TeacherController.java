package demo1.Controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import demo1.SpringRepository.SubjectRepository;
import demo1.SpringRepository.TeacherRepository;
import demo1.pojo.Subjects;
import demo1.pojo.Teacher;

@RestController
public class TeacherController {

	@Autowired
	private SubjectRepository subjectRepository;

	@Autowired
	private TeacherRepository teacherRepository;

	@PostMapping("/teacher/{sid}")
	public Teacher saveTeacher(@RequestBody Teacher tch, @PathVariable int sid) {
		Subjects subjects = subjectRepository.findById(sid).orElseThrow(() -> new RuntimeException("Inavlid id"));
		subjects.setTeacher(tch);
		List<Subjects> list=new ArrayList<>();
		list.add(subjects);
		tch.setSubjects(list);
		return teacherRepository.save(tch);

	}
}
