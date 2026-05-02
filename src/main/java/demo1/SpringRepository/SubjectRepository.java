package demo1.SpringRepository;

import org.springframework.data.jpa.repository.JpaRepository;

import demo1.pojo.Subjects;

public interface SubjectRepository extends JpaRepository<Subjects, Integer>{

}
