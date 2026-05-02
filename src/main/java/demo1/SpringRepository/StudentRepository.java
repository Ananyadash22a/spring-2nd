package demo1.SpringRepository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import demo1.pojo.Student;

@Repository
public interface StudentRepository extends JpaRepository<Student, Integer>{
			
	@Query(value = "select s from Student s where s.age=:age")
	List<Student> getAllByAge(int age);
	
	
	List<Student> getAllByName(String name);
	
	@Query(value = "select s from Student s where s.age>=age")
	List<Student> getAllByAgeGreaterThanEqual(int age);

	//List<Student> getAllByNameStartsWith(char a);
	
	@Modifying
	@Transactional
	@Query(value = "UPDATE Student s set s.name=:name where s.id=:id")
	int customupdate(@Param("id") int id,String name);

	
	@Modifying
	@Transactional
	@Query(value = "INSERT into Student (id,name,age) values(:id,:name,:age)",nativeQuery = true)
	void customsave(@Param("id") int id,@Param("name")String name,@Param("age")int age);
	
	
}
