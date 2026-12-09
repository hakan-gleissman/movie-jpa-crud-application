package se.sprinto.hakan.moviejpa.model;

import jakarta.persistence.*;

@Entity
//@Table(name = "movie_jpa")
public class Movie {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false, length = 100)
    private String title;

    public Movie(String title) {
        this.title = title;
    }

    public Movie() {
    }

    public Long getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }
}
