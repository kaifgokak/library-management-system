package com.example.library.config;

import com.example.library.model.Author;
import com.example.library.model.Book;
import com.example.library.repository.AuthorRepository;
import com.example.library.repository.BookRepository;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.List;

@Component
@RequiredArgsConstructor
public class DataLoader {
  private final AuthorRepository authorRepository;
  private final BookRepository bookRepository;

  @PostConstruct
  public void load() {
    if(authorRepository.count() == 0) {
      Author a1 = new Author();
      a1.setName("Jane Austen");
      a1.setEmail("jane.austen@example.com");
      authorRepository.save(a1);

      Book b1 = new Book();
      b1.setTitle("Pride and Prejudice");
      b1.setIsbn("ISBN-1111");
      b1.setPublishedDate(LocalDate.of(1813,1,28));
      b1.setAuthor(a1);
      bookRepository.save(b1);

      Author a2 = new Author();
      a2.setName("Mark Twain");
      a2.setEmail("mark.twain@example.com");
      authorRepository.save(a2);
    }
  }
}
