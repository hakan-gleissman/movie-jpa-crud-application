package se.sprinto.hakan.moviejpa;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import se.sprinto.hakan.moviejpa.model.Movie;
import se.sprinto.hakan.moviejpa.repository.MovieRepository;

import java.util.List;
import java.util.Optional;

@SpringBootApplication
public class MovieJpaApplication implements CommandLineRunner {
    private final MovieRepository movieRepository;

    //Anropas av Spring
    public MovieJpaApplication(MovieRepository movieRepository) {
        this.movieRepository = movieRepository;
    }


    public static void main(String[] args) {
        SpringApplication.run(MovieJpaApplication.class, args);
    }

    @Override
    public void run(String... args) {
        createMovie();
        findAndUpdateMovie();
        createInception();
        findAndDeleteMovie();
        findMoviesByTitle();
    }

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
