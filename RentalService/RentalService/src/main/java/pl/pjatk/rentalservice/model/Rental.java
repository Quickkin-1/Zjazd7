package pl.pjatk.rentalservice.model;

import io.swagger.v3.oas.annotations.media.Schema;
import java.time.LocalDate;

@Schema(description = "Model reprezentujący wypożyczenie filmu")
public class Rental {

    @Schema(description = "Unikalny identyfikator wypożyczenia",
            example = "101",
            accessMode = Schema.AccessMode.READ_ONLY)
    private Long id;

    @Schema(description = "Identyfikator wypożyczonego filmu (z MovieService)",
            example = "1",
            requiredMode = Schema.RequiredMode.REQUIRED)
    private Long movieId;

    @Schema(description = "Identyfikator użytkownika (email lub ID)",
            example = "jan.kowalski@example.com",
            requiredMode = Schema.RequiredMode.REQUIRED)
    private String userId;

    @Schema(description = "Data wypożyczenia",
            example = "2026-06-01",
            accessMode = Schema.AccessMode.READ_ONLY)
    private LocalDate rentalDate;

    @Schema(description = "Data zwrotu (null jeśli aktywne)",
            example = "2026-06-06",
            accessMode = Schema.AccessMode.READ_ONLY)
    private LocalDate returnDate;

    @Schema(description = "Status wypożyczenia",
            example = "ACTIVE",
            allowableValues = {"ACTIVE", "RETURNED"},
            accessMode = Schema.AccessMode.READ_ONLY)
    private String status;

    // Konstruktory
    public Rental() {}

    public Rental(Long id, Long movieId, String userId, LocalDate rentalDate, LocalDate returnDate, String status) {
        this.id = id;
        this.movieId = movieId;
        this.userId = userId;
        this.rentalDate = rentalDate;
        this.returnDate = returnDate;
        this.status = status;
    }

    // Gettery i settery
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getMovieId() { return movieId; }
    public void setMovieId(Long movieId) { this.movieId = movieId; }

    public String getUserId() { return userId; }
    public void setUserId(String userId) { this.userId = userId; }

    public LocalDate getRentalDate() { return rentalDate; }
    public void setRentalDate(LocalDate rentalDate) { this.rentalDate = rentalDate; }

    public LocalDate getReturnDate() { return returnDate; }
    public void setReturnDate(LocalDate returnDate) { this.returnDate = returnDate; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}