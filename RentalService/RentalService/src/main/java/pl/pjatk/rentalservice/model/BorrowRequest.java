package pl.pjatk.rentalservice.model;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

@Schema(description = "Żądanie wypożyczenia filmu")
public class BorrowRequest {

    @Schema(description = "Identyfikator filmu do wypożyczenia",
            example = "1",
            requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "movieId nie może być null")
    @Min(value = 1, message = "movieId musi być większe niż 0")
    private Long movieId;

    @Schema(description = "Identyfikator użytkownika",
            example = "jan.kowalski@example.com",
            requiredMode = Schema.RequiredMode.REQUIRED)
    @NotBlank(message = "userId nie może być pusty")
    private String userId;

    public BorrowRequest() {}

    public BorrowRequest(Long movieId, String userId) {
        this.movieId = movieId;
        this.userId = userId;
    }

    public Long getMovieId() { return movieId; }
    public void setMovieId(Long movieId) { this.movieId = movieId; }

    public String getUserId() { return userId; }
    public void setUserId(String userId) { this.userId = userId; }
}