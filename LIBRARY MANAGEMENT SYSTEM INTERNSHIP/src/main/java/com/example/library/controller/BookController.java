package com.example.library.controller;

import com.example.library.dto.BookDto;
import com.example.library.model.Book;
import com.example.library.service.BookService;
import io.swagger.v3.oas.annotations.Operation;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.*;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/books")
@RequiredArgsConstructor
public class BookController {
  private final BookService bookService;

  @Operation(summary = "List books", description = "Returns a paginated list of books, with author relation")
  @GetMapping
  public Page<Book> list(@RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "10") int size){
    return bookService.listAll(PageRequest.of(page, size));
  }

  @Operation(summary = "Get book by id")
  @GetMapping("/{id}")
  public Book get(@PathVariable Long id){ return bookService.get(id); }

  @Operation(summary = "Create book")
  @PostMapping
  public ResponseEntity<Book> create(@Valid @RequestBody BookDto dto){
    Book saved = bookService.create(dto);
    return ResponseEntity.ok(saved);
  }

  @Operation(summary = "Update book")
  @PutMapping("/{id}")
  public Book update(@PathVariable Long id, @Valid @RequestBody BookDto dto){ return bookService.update(id, dto); }

  @Operation(summary = "Delete book")
  @DeleteMapping("/{id}")
  public ResponseEntity<?> delete(@PathVariable Long id){ bookService.delete(id); return ResponseEntity.noContent().build(); }
}
