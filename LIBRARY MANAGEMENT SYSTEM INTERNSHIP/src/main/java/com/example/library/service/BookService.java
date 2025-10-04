package com.example.library.service;

import com.example.library.dto.BookDto;
import com.example.library.model.Author;
import com.example.library.model.Book;
import com.example.library.repository.AuthorRepository;
import com.example.library.repository.BookRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

@Service
@RequiredArgsConstructor
public class BookService {
  private final BookRepository bookRepository;
  private final AuthorRepository authorRepository;

  public Page<Book> listAll(Pageable pageable){
    return bookRepository.findAll(pageable);
  }

  public Book get(Long id){
    return bookRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("Book not found"));
  }

  public Book create(BookDto dto){
    if(bookRepository.existsByIsbn(dto.getIsbn())) throw new IllegalArgumentException("ISBN already exists");
    Author author = authorRepository.findById(dto.getAuthorId()).orElseThrow(() -> new IllegalArgumentException("Author not found"));
    Book b = new Book();
    b.setTitle(dto.getTitle()); b.setIsbn(dto.getIsbn()); b.setPublishedDate(dto.getPublishedDate() == null ? LocalDate.now() : dto.getPublishedDate());
    b.setAuthor(author);
    return bookRepository.save(b);
  }

  public Book update(Long id, BookDto dto){
    Book b = get(id);
    if(!b.getIsbn().equals(dto.getIsbn()) && bookRepository.existsByIsbn(dto.getIsbn())) throw new IllegalArgumentException("ISBN already exists");
    Author author = authorRepository.findById(dto.getAuthorId()).orElseThrow(() -> new IllegalArgumentException("Author not found"));
    b.setTitle(dto.getTitle()); b.setIsbn(dto.getIsbn()); b.setPublishedDate(dto.getPublishedDate());
    b.setAuthor(author);
    return bookRepository.save(b);
  }

  public void delete(Long id){
    Book b = get(id);
    bookRepository.delete(b);
  }
}
