package pl.pjatk.rentalservice.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import pl.pjatk.rentalservice.model.BorrowRequest;
import pl.pjatk.rentalservice.model.Rental;
import pl.pjatk.rentalservice.model.ReturnRequest;
import pl.pjatk.rentalservice.service.RentalService;

import java.util.List;

@RestController
@RequestMapping("/api/rentals")
@Tag(name = "Rentals", description = "Endpointy do zarządzania wypożyczeniami")
class RentalController {

    private final RentalService rentalService;

    public RentalController(RentalService rentalService) {
        this.rentalService = rentalService;
    }

    @Operation(
            summary = "Wypożycz film",
            description = "Tworzy nowe wypożyczenie filmu. Automatycznie zmniejsza liczbę dostępnych kopii w MovieService."
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Film został wypożyczony"),
            @ApiResponse(responseCode = "400", description = "Brak dostępnych kopii lub film nie istnieje"),
            @ApiResponse(responseCode = "503", description = "Błąd komunikacji z MovieService")
    })
    @PostMapping("/borrow")
    public ResponseEntity<Rental> borrowMovie(
            @Parameter(description = "Żądanie wypożyczenia", required = true)
            @Valid @RequestBody BorrowRequest request) {
        Rental rental = rentalService.borrowMovie(request.getMovieId(), request.getUserId());
        return ResponseEntity.ok(rental);
    }

    @Operation(
            summary = "Zwróć film",
            description = "Oznacza wypożyczenie jako zwrócone. Automatycznie zwiększa liczbę dostępnych kopii w MovieService."
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Film został zwrócony"),
            @ApiResponse(responseCode = "400", description = "Wypożyczenie już zostało zwrócone"),
            @ApiResponse(responseCode = "404", description = "Wypożyczenie nie istnieje")
    })
    @PostMapping("/return")
    public ResponseEntity<Rental> returnMovie(
            @Parameter(description = "Żądanie zwrotu", required = true)
            @Valid @RequestBody ReturnRequest request) {
        Rental rental = rentalService.returnMovie(request.getRentalId());
        return ResponseEntity.ok(rental);
    }

    @Operation(
            summary = "Pobierz wypożyczenia użytkownika",
            description = "Zwraca listę wszystkich wypożyczeń (aktywnych i zakończonych) dla danego użytkownika"
    )
    @ApiResponse(responseCode = "200", description = "Lista wypożyczeń została pobrana")
    @GetMapping("/user/{userId}")
    public ResponseEntity<List<Rental>> getUserRentals(
            @Parameter(description = "Identyfikator użytkownika", example = "jan.kowalski@example.com", required = true)
            @PathVariable String userId) {
        return ResponseEntity.ok(rentalService.getRentalsByUser(userId));
    }

    @Operation(
            summary = "Pobierz aktywne wypożyczenia",
            description = "Zwraca listę wszystkich aktualnie aktywnych wypożyczeń (niezwróconych)"
    )
    @ApiResponse(responseCode = "200", description = "Lista aktywnych wypożyczeń została pobrana")
    @GetMapping("/active")
    public ResponseEntity<List<Rental>> getActiveRentals() {
        return ResponseEntity.ok(rentalService.getActiveRentals());
    }

    @Operation(
            summary = "Pobierz wypożyczenie po ID",
            description = "Zwraca szczegóły pojedynczego wypożyczenia"
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Wypożyczenie znalezione"),
            @ApiResponse(responseCode = "404", description = "Wypożyczenie nie istnieje")
    })
    @GetMapping("/{id}")
    public ResponseEntity<Rental> getRentalById(
            @Parameter(description = "Identyfikator wypożyczenia", example = "101", required = true)
            @PathVariable Long id) {
        return rentalService.getRentalById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
}