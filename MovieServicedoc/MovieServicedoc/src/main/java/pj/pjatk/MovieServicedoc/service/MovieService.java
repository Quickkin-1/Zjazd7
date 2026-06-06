package pl.pjatk.movieservicedoc.service;

import pl.pjatk.movieservicedoc.model.Movie;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class MovieService {
    private final List<Movie> movies = new ArrayList<>();
    private final AtomicLong idGenerator = new AtomicLong(1);

    public MovieService() {
        // Dane początkowe
        movies.add(new Movie(idGenerator.getAndIncrement(), "Oppenheimer", "Christopher Nolan", 2023, "Biograficzny", 5));
        movies.add(new Movie(idGenerator.getAndIncrement(), "Barbie", "Greta Gerwig", 2023, "Komedia", 3));
    }

    public List<Movie> getAllMovies() {
        return movies;
    }

    public Optional<Movie> getMovieById(Long id) {
        return movies.stream()
                .filter(m -> m.getId().equals(id))
                .findFirst();
    }

    public Movie addMovie(Movie movie) {
        movie.setId(idGenerator.getAndIncrement());
        movies.add(movie);
        return movie;
    }

    public Optional<Movie> updateMovie(Long id, Movie updatedMovie) {
        return getMovieById(id).map(existing -> {
            existing.setTitle(updatedMovie.getTitle());
            existing.setDirector(updatedMovie.getDirector());
            existing.setReleaseYear(updatedMovie.getReleaseYear());
            existing.setGenre(updatedMovie.getGenre());
            existing.setAvailableCopies(updatedMovie.getAvailableCopies());
            return existing;
        });
    }

    public boolean deleteMovie(Long id) {
        return movies.removeIf(m -> m.getId().equals(id));
    }

    public Optional<Movie> updateMovieCopies(Long id, int change) {
        return getMovieById(id).map(movie -> {
            int newCopies = movie.getAvailableCopies() + change;
            if (newCopies < 0) {
                throw new RuntimeException("Nie można zmniejszyć poniżej 0");
            }
            movie.setAvailableCopies(newCopies);
            return movie;
        });
    }
}