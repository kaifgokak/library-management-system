package com.example.library.service;

import com.example.library.dto.AuthorDto;
import com.example.library.model.Author;
import com.example.library.repository.AuthorRepository;
import com.example.library.repository.BookRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthorService {
  private final AuthorRepository authorRepository;
  private final BookRepository bookRepository;

  public Page<Author> listAll(Pageable pageable){
    return authorRepository.findAll(pageable);
  }

  public Author get(Long id){
    return authorRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("Author not found"));
  }

  public Author create(AuthorDto dto){
    if(authorRepository.existsByEmail(dto.getEmail())) throw new IllegalArgumentException("Email already exists");
    Author a = new Author();
    a.setName(dto.getName()); a.setEmail(dto.getEmail());
    return authorRepository.save(a);
  }

  public Author update(Long id, AuthorDto dto){
    Author a = get(id);
    if(!a.getEmail().equals(dto.getEmail()) && authorRepository.existsByEmail(dto.getEmail())) throw new IllegalArgumentException("Email already exists");
    a.setName(dto.getName()); a.setEmail(dto.getEmail());
    return authorRepository.save(a);
  }

  public void delete(Long id){
    Author a = get(id);
    // prevent deletion if associated books exist
    if(a.getBooks() != null && !a.getBooks().isEmpty()){
      throw new IllegalArgumentException("Cannot delete author with associated books");
    }
    authorRepository.delete(a);
  }
}
