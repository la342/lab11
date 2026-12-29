package com.mycompany.lab11;
import java.util.ArrayList;

enum Genre {
    THRILLER, HORROR, COMEDY
}

class Movie {
    private String name;
    private Genre genre;

    public Movie(String name, Genre genre) {
        this.name = name;
        this.genre = genre;
    }

    public String getName() {
        return name;
    }

    public Genre getGenre() {
        return genre;
    }
}

interface Observer {
    void update(Movie movie);
}

interface Subject {
    void addObserver(Observer o);
    void removeObserver(Observer o);
    void notifyObservers(Movie movie);
}

class User implements Observer {
    private String name;
    private ArrayList<Genre> favorites = new ArrayList<>();

    public User(String name) {
        this.name = name;
    }

    public void addFavorite(Genre genre) {
        if (!favorites.contains(genre)) {
            favorites.add(genre);
        }
    }

    public void removeFavorite(Genre genre) {
        favorites.remove(genre);
    }

    @Override
    public void update(Movie movie) {
        // only notify if the user likes this genre
        if (favorites.contains(movie.getGenre())) {
            System.out.println("Hi " + name + ", new " + movie.getGenre()
                    + " movie: " + movie.getName());
        }
    }
}

class MovieFlix implements Subject {
    private ArrayList<Observer> observers = new ArrayList<>();
    private ArrayList<Movie> movies = new ArrayList<>();

    @Override
    public void addObserver(Observer o) {
        if (!observers.contains(o)) {
            observers.add(o);
        }
    }

    @Override
    public void removeObserver(Observer o) {
        observers.remove(o);
    }

    @Override
    public void notifyObservers(Movie movie) {
        for (Observer o : observers) {
            o.update(movie);
        }
    }

    public void uploadMovie(Movie movie) {
        movies.add(movie);
        System.out.println("\nUploaded: " + movie.getName());
        notifyObservers(movie);
    }
}

public class Lab11 {
    public static void main(String[] args) {
        MovieFlix app = new MovieFlix();

        User ahmad = new User("Ahmad");
        User sara = new User("Sara");

        ahmad.addFavorite(Genre.HORROR);
        sara.addFavorite(Genre.COMEDY);
        sara.addFavorite(Genre.THRILLER);

        app.addObserver(ahmad);
        app.addObserver(sara);

        app.uploadMovie(new Movie("The Conjuring", Genre.HORROR));
        app.uploadMovie(new Movie("The Mask", Genre.COMEDY));

        // Ahmad changes his favorites
        ahmad.removeFavorite(Genre.HORROR);
        ahmad.addFavorite(Genre.THRILLER);

        app.uploadMovie(new Movie("Se7en", Genre.THRILLER));
        app.uploadMovie(new Movie("Insidious", Genre.HORROR));
    }
}