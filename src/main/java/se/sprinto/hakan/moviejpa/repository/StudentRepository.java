package se.sprinto.hakan.moviejpa.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import se.sprinto.hakan.moviejpa.model.Student;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {
    //CRUD-metoder finns redan tillgängliga för klassen Student
}
