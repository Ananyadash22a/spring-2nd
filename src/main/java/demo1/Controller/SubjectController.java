package demo1.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import demo1.SpringRepository.SubjectRepository;

import demo1.pojo.Subjects;

@RestController
public class SubjectController {

	@Autowired
	private SubjectRepository subjectRepository;

	@PostMapping("/subject")
	public Subjects assignTeacher(@RequestBody Subjects subjects) {

		return subjectRepository.save(subjects);
	}

}
