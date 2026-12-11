package se.sprinto.hakan.moviejpa;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import se.sprinto.hakan.moviejpa.model.Movie;
import se.sprinto.hakan.moviejpa.model.Student;
import se.sprinto.hakan.moviejpa.repository.MovieRepository;
import se.sprinto.hakan.moviejpa.repository.StudentRepository;

import java.util.List;
import java.util.Optional;

@SpringBootApplication
public class MovieJpaApplication implements CommandLineRunner {
    private final MovieRepository movieRepository;
    private final StudentRepository studentRepository;


    //Anropas av Spring
    public MovieJpaApplication(MovieRepository movieRepository, StudentRepository studentRepository) {
        this.movieRepository = movieRepository;
        this.studentRepository = studentRepository;

    }


    public static void main(String[] args) {
        //applikationen startar
        //Spring startar upp en applikations-kontext
        //den läser in värden från application.properties
        //den skapar upp en connection pool mot vår databas
        //den scannar vår applikation efter annoterade klasser
        //skapar även instanser av inbyggda Spring-klasser

        //dependency injection för att koppla ihop annoterade klasser
        SpringApplication.run(MovieJpaApplication.class, args);
    }

    /*
        run-metod för eftermiddagens code along
        run-metod för förmiddagens code along finns längre ned här i samma klass
     */
    @Override
    public void run(String... args) throws Exception {
        List<Student> studentList =
                studentRepository.searchByLastName("Gleissman");
        for (Student student : studentList) {
            IO.println(student);
        }

        //1. spara en student
        //saveStudent(new Student("Kalle", "Persson"));


        //2. hämta alla studenter
        for (Student student : getStudents()) {
            //IO.println(student);
        }
        //3. hämta en student
        Optional<Student> optionalStudent = getStudent(7L);
        if (optionalStudent.isEmpty()) {
            //ingen student hittad
            //IO.println("Ingen student hittad");
        } else {
            //studenten hittad
            Student student = optionalStudent.get();
            //uppdatera firstName
            //student.setFirstName("Lasse");
            //uppdatera denna student i databasen
            //genererar en UPDATE student SET firstname=?, lastname=? WHERE id=?
            saveOrUpdateStudent(student);
            //nedan kodrad tar bort studenten istället för att uppdatera
            //deleteStudent(student);
        }
    }

    //SQL som utförs: DELETE FROM student WHERE id = ?
    private void deleteStudent(Student student) {
        studentRepository.delete(student);
    }

    //Sparar en ny student till databasen - en INSERT i tabellen utförs
    //Eller: uppdaterar en befintlig student (om instansen har ett id som finns i db)
    private void saveOrUpdateStudent(Student student) {
        studentRepository.save(student);
    }

    //Returnerar alla studenter i en lista
    private List<Student> getStudents() {
        //SELECT * FROM student utförs med metoden findAll()
        //Hibernate mappar varje rad i databasen till instanser av Student
        //och skapar en lista med studenter
        return studentRepository.findAll();
    }

    private Optional<Student> getStudent(Long id) {
        //anropa findById i studentRepository
        //den returnerar en enda student med angivet ID
        //genererar SELECT * FROM student WHERE id = ?
        //Hibernate mappar raden (om den hittas) till en instans av Student
        return studentRepository.findById(id);
    }


    /*
        Koden från förmiddagens code-along här nedanför
        Avkommentera run-metoden nedan för att köra den koden
        Då måste du även kommentera bort run-metoden som ligger längre upp här i samma klass
     */

//    @Override
//    public void run(String... args) {
//        createMovie();
//        findAndUpdateMovie();
//        createInception();
//        findAndDeleteMovie();
//        findMoviesByTitle();
//    }

    private void createMovie() {
        // Skapa ett nytt Movie-objekt som ännu saknar id.
        Movie movie = new Movie("E.T");

        // Spara filmen. Hibernate utför INSERT och MySQL genererar id:t.
        movieRepository.save(movie);
    }

    private void findAndUpdateMovie() {
        // Hämta filmen med id 1. Resultatet kan vara tomt.
        Optional<Movie> result = movieRepository.findById(1L);

        // Kontrollera om filmen finns.
        if (result.isPresent()) {
            // Hämta Movie-objektet från Optional.
            Movie movie = result.get();

            // Skriv ut filmens nuvarande titel.
            IO.println("Film hittad med titel: " + movie.getTitle());

            // Ändra titeln i Java-objektet.
            movie.setTitle("E.T 2");

            // Spara ändringen i databasen med UPDATE.
            movieRepository.save(movie);
        } else {
            IO.println("Ingen film hittad");
        }
    }

    private void createInception() {
        // Skapa ett nytt Movie-objekt.
        Movie inception = new Movie("Inception");

        // Spara filmen i databasen med INSERT.
        movieRepository.save(inception);
    }

    private void findAndDeleteMovie() {
        // Hämta filmen med id 2.
        Optional<Movie> result = movieRepository.findById(2L);

        if (result.isPresent()) {
            // Hämta Movie-objektet från Optional.
            Movie movie = result.get();

            IO.println("Film med id 2 hittad med titel: "
                    + movie.getTitle());

            // Ta bort filmen från databasen med DELETE.
            movieRepository.delete(movie);
        } else {
            IO.println("Ingen film med id 2 hittad");
        }
    }

    private void findMoviesByTitle() {
        // Hämta alla filmer vars titel matchar "E.T 2".
        List<Movie> movies = movieRepository.findByTitle("E.T 2");

        // Gå igenom resultatlistan och skriv ut varje films titel.
        for (Movie movie : movies) {
            IO.println("Film hittad med titel:");
            IO.println(movie.getTitle());
        }
    }
}
