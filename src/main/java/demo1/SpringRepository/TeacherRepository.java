package demo1.SpringRepository;

import org.springframework.data.jpa.repository.JpaRepository;

import demo1.pojo.Teacher;

public interface TeacherRepository extends JpaRepository<Teacher, Integer>{

}
