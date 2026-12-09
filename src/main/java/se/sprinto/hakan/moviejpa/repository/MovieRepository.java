package se.sprinto.hakan.moviejpa.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import se.sprinto.hakan.moviejpa.model.Movie;

import java.util.List;

@Repository
public interface MovieRepository extends JpaRepository<Movie, Long> {

    //CRUD

    //save() - om ny entitet utförs en INSERT i tabellen Movie
    //save() - om befintlig entitet med ID utförs en UPDATE
    //findById() - SELECT * FROM movie WHERE id = ?
    //delete() - DELETE FROM movie WHERE id = ?
    //deleteById()

    //Egen metod som frågar efter film med viss titel
    //Följer Springs namnkonvention findBy
    //SELECT * FROM movie WHERE title = ?
    List<Movie> findByTitle(String title);

}
