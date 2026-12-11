package se.sprinto.hakan.moviejpa.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import se.sprinto.hakan.moviejpa.model.Student;

import java.util.List;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {
    //CRUD-metoder finns redan tillgängliga för klassen Student

    //SELECT * FROM student WHERE last_name = ?
    List<Student> findByLastName(String lastName);

    List<Student> findByFirstNameIgnoreCase(String firstName);


    //SELECT * FROM student WHERE last_name = ?
    //JPQL
    @Query("SELECT s FROM Student s WHERE s.lastName = :lastName")
    List<Student> searchByLastName(String lastName);
}
