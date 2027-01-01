package com.open.spring.mvc.choices;

import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/** The survey as JSON. Anyone can read it. SecurityConfig asks for a login before a PUT gets here. */
@RestController
@RequestMapping("/api/choices")
public class ChoiceApiController {

    private final ChoiceJpaRepository repository;

    public ChoiceApiController(ChoiceJpaRepository repository) {
        this.repository = repository;
    }

    @GetMapping("/count")
    public Map<String, Long> count() {
        return Map.of("count", repository.count());
    }

    @GetMapping
    public List<Choice> list() {
        return repository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Choice> one(@PathVariable Long id) {
        return ResponseEntity.of(repository.findById(id)); // 200 with the choice, or 404
    }

    @PutMapping("/up/{id}")
    public ResponseEntity<Choice> up(@PathVariable Long id) {
        Optional<Choice> found = repository.findById(id);
        if (found.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        Choice choice = found.get();
        choice.voteUp();
        return ResponseEntity.ok(repository.save(choice));
    }

    @PutMapping("/down/{id}")
    public ResponseEntity<Choice> down(@PathVariable Long id) {
        Optional<Choice> found = repository.findById(id);
        if (found.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        Choice choice = found.get();
        choice.voteDown();
        return ResponseEntity.ok(repository.save(choice));
    }
}
