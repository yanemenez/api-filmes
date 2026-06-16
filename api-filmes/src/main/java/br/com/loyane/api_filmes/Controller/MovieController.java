package br.com.loyane.api_filmes.Controller;

import br.com.loyane.api_filmes.dto.MovieRequestDTO;
import br.com.loyane.api_filmes.dto.MovieResponseDTO;
import br.com.loyane.api_filmes.service.MovieService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/movies")
@CrossOrigin(origins = "*")
public class MovieController {

    @Autowired
    private MovieService movieService;

    @GetMapping
    public ResponseEntity<List<MovieResponseDTO>> findAll() {
        List<MovieResponseDTO> movies = movieService.findAll();
        return ResponseEntity.ok(movies);
    }

    @GetMapping("/{id}")
    public ResponseEntity<MovieResponseDTO> findById(@PathVariable Long id) {
        return movieService.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<MovieResponseDTO> create(@Valid @RequestBody MovieRequestDTO movieDTO) {
        try {
            MovieResponseDTO createdMovie = movieService.save(movieDTO);
            return ResponseEntity.status(HttpStatus.CREATED).body(createdMovie);
        }catch (RuntimeException e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<MovieResponseDTO> update(
            @PathVariable Long id,
            @Valid @RequestBody MovieRequestDTO movieDTO) {
        return movieService.update(id, movieDTO)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        if (movieService.delete(id)) {
            return  ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
    //Get - buscar por título
    @GetMapping("/search")
    public ResponseEntity<List<MovieResponseDTO>> searchByTitle (
            @RequestParam String title) {
        List<MovieResponseDTO> movies = movieService.findByTitle(title);
        return  ResponseEntity.ok(movies);
    }
    //Get - filtrar por gênero
    @GetMapping("/genre/{genre}")
    public ResponseEntity<List<MovieResponseDTO>> findByGenre (
            @PathVariable String genre) {
        List<MovieResponseDTO> movies = movieService.findByGenre(genre);
        return ResponseEntity.ok(movies);
    }
    //Get - filtrar por ano
    @GetMapping("/year/{year}")
    public ResponseEntity<List<MovieResponseDTO>> findByYear (
            @PathVariable Integer year) {
        List<MovieResponseDTO> movies = movieService.findByYear(year);
        return ResponseEntity.ok(movies);
    }

    //Get - filtrar por nora mínima
    @GetMapping("/rating")
    public ResponseEntity<List<MovieResponseDTO>> findByMinimumRating(
            @RequestParam Double min) {
        List<MovieResponseDTO> movies = movieService.findByMinimumRating(min);
        return ResponseEntity.ok(movies);
    }
}
