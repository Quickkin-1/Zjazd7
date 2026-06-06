package pl.pjatk.rentalservice.model;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

@Schema(description = "Żądanie zwrotu wypożyczonego filmu")
public class ReturnRequest {

    @Schema(description = "Identyfikator wypożyczenia do zwrotu",
            example = "101",
            requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "rentalId nie może być null")
    @Min(value = 1, message = "rentalId musi być większe niż 0")
    private Long rentalId;

    public ReturnRequest() {}

    public ReturnRequest(Long rentalId) {
        this.rentalId = rentalId;
    }

    public Long getRentalId() { return rentalId; }
    public void setRentalId(Long rentalId) { this.rentalId = rentalId; }
}