package pl.pjatk.rentalservice.service;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.server.ResponseStatusException;
import pl.pjatk.rentalservice.model.Rental;
import java.time.LocalDate;
import java.util.*;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class RentalService {
    private final List<Rental> rentals = new ArrayList<>();
    private final AtomicLong idGenerator = new AtomicLong(1);
    private final RestTemplate restTemplate;
    private final String MOVIE_SERVICE_URL = "http://localhost:8080/api/movies";

    public RentalService(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public Rental borrowMovie(Long movieId, String userId) {
        try {
            Map movie = restTemplate.getForObject(MOVIE_SERVICE_URL + "/" + movieId, Map.class);
            if (movie == null) {
                throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Film nie istnieje");
            }

            int availableCopies = (int) movie.get("availableCopies");
            if (availableCopies <= 0) {
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Brak dostępnych kopii");
            }


        } catch (Exception e) {
            throw new ResponseStatusException(HttpStatus.SERVICE_UNAVAILABLE, "Błąd komunikacji z MovieService");
        }

        Rental rental = new Rental();
        rental.setId(idGenerator.getAndIncrement());
        rental.setMovieId(movieId);
        rental.setUserId(userId);
        rental.setRentalDate(LocalDate.now());
        rental.setStatus("ACTIVE");
        rentals.add(rental);

        return rental;
    }

    public Rental returnMovie(Long rentalId) {
        Rental rental = findRentalById(rentalId);

        if (!"ACTIVE".equals(rental.getStatus())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Wypożyczenie już zostało zwrócone");
        }

        rental.setReturnDate(LocalDate.now());
        rental.setStatus("RETURNED");


        return rental;
    }

    public List<Rental> getRentalsByUser(String userId) {
        return rentals.stream()
                .filter(r -> r.getUserId().equals(userId))
                .toList();
    }

    public List<Rental> getActiveRentals() {
        return rentals.stream()
                .filter(r -> "ACTIVE".equals(r.getStatus()))
                .toList();
    }

    public Optional<Rental> getRentalById(Long id) {
        return rentals.stream()
                .filter(r -> r.getId().equals(id))
                .findFirst();
    }

    private Rental findRentalById(Long id) {
        return getRentalById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Wypożyczenie nie istnieje"));
    }
}