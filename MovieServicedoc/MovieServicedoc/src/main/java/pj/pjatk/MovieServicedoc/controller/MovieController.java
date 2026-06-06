package pj.pjatk.MovieServicedoc.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import pl.pjatk.movieservicedoc.model.Movie;
import pl.pjatk.movieservicedoc.service.MovieService;

import java.util.List;

@RestController
@RequestMapping("/api/movies")
@Tag(name = "Movies", description = "Endpointy do zarządzania filmami")
public class MovieController {

    private final MovieService movieService;

    public MovieController(MovieService movieService) {
        this.movieService = movieService;
    }

    @Operation(
            summary = "Pobierz wszystkie filmy",
            description = "Zwraca listę wszystkich filmów dostępnych w systemie"
    )
    @ApiResponse(
            responseCode = "200",
            description = "Lista filmów została pobrana pomyślnie",
            content = @Content(mediaType = "application/json", schema = @Schema(implementation = Movie.class))
    )
    @GetMapping
    public ResponseEntity<List<Movie>> getAllMovies() {
        return ResponseEntity.ok(movieService.getAllMovies());
    }

    @Operation(
            summary = "Pobierz film po ID",
            description = "Zwraca szczegóły konkretnego filmu na podstawie jego identyfikatora"
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Film znaleziony"),
            @ApiResponse(responseCode = "404", description = "Film nie został znaleziony",
                    content = @Content(mediaType = "application/json"))
    })
    @GetMapping("/{id}")
    public ResponseEntity<Movie> getMovieById(
            @Parameter(description = "Identyfikator filmu", example = "1", required = true)
            @PathVariable Long id) {
        return movieService.getMovieById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @Operation(
            summary = "Dodaj nowy film",
            description = "Tworzy nowy film w systemie. ID jest generowane automatycznie."
    )
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Film został utworzony"),
            @ApiResponse(responseCode = "400", description = "Nieprawidłowe dane wejściowe")
    })
    @PostMapping
    public ResponseEntity<Movie> addMovie(
            @Parameter(description = "Obiekt filmu do dodania", required = true)
            @RequestBody Movie movie) {
        Movie saved = movieService.addMovie(movie);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    @Operation(
            summary = "Aktualizuj film",
            description = "Aktualizuje dane istniejącego filmu (zastępuje wszystkie pola)"
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Film został zaktualizowany"),
            @ApiResponse(responseCode = "404", description = "Film nie został znaleziony"),
            @ApiResponse(responseCode = "400", description = "Nieprawidłowe dane wejściowe")
    })
    @PutMapping("/{id}")
    public ResponseEntity<Movie> updateMovie(
            @Parameter(description = "Identyfikator filmu", example = "1", required = true)
            @PathVariable Long id,
            @Parameter(description = "Zaktualizowany obiekt filmu", required = true)
            @RequestBody Movie movie) {
        return movieService.updateMovie(id, movie)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @Operation(
            summary = "Usuń film",
            description = "Usuwa film z systemu na podstawie ID"
    )
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Film został usunięty"),
            @ApiResponse(responseCode = "404", description = "Film nie został znaleziony")
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteMovie(
            @Parameter(description = "Identyfikator filmu", example = "1", required = true)
            @PathVariable Long id) {
        if (movieService.deleteMovie(id)) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }

    @Operation(
            summary = "Aktualizuj liczbę kopii",
            description = "Zwiększa lub zmniejsza liczbę dostępnych kopii filmu"
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Liczba kopii została zaktualizowana"),
            @ApiResponse(responseCode = "404", description = "Film nie został znaleziony"),
            @ApiResponse(responseCode = "400", description = "Próba ustawienia liczby kopii poniżej 0")
    })
    @PutMapping("/{id}/updateCopies")
    public ResponseEntity<Movie> updateAvailableCopies(
            @Parameter(description = "Identyfikator filmu", example = "1", required = true)
            @PathVariable Long id,
            @Parameter(description = "Zmiana liczby kopii (może być ujemna)", example = "-1", required = true)
            @RequestParam int change) {
        return movieService.updateMovieCopies(id, change)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
}