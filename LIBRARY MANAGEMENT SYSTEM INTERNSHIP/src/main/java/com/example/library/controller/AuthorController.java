package com.example.library.controller;

import com.example.library.dto.AuthorDto;
import com.example.library.model.Author;
import com.example.library.service.AuthorService;
import io.swagger.v3.oas.annotations.Operation;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.*;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/authors")
@RequiredArgsConstructor
public class AuthorController {
  private final AuthorService authorService;

  @Operation(summary = "List authors", description = "Returns a paginated list of authors")
  @GetMapping
  public Page<Author> list(@RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "10") int size){
    return authorService.listAll(PageRequest.of(page, size));
  }

  @Operation(summary = "Get author by id")
  @GetMapping("/{id}")
  public Author get(@PathVariable Long id){ return authorService.get(id); }

  @Operation(summary = "Create author")
  @PostMapping
  public ResponseEntity<Author> create(@Valid @RequestBody AuthorDto dto){
    Author saved = authorService.create(dto);
    return ResponseEntity.ok(saved);
  }

  @Operation(summary = "Update author")
  @PutMapping("/{id}")
  public Author update(@PathVariable Long id, @Valid @RequestBody AuthorDto dto){ return authorService.update(id, dto); }

  @Operation(summary = "Delete author")
  @DeleteMapping("/{id}")
  public ResponseEntity<?> delete(@PathVariable Long id){ authorService.delete(id); return ResponseEntity.noContent().build(); }
}
