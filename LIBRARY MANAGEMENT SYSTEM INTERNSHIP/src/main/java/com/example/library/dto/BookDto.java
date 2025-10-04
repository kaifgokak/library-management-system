package com.example.library.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class BookDto {
  private Long id;

  @NotBlank(message = "Title is required")
  private String title;

  @NotBlank(message = "ISBN is required")
  private String isbn;

  private LocalDate publishedDate;

  @NotNull(message = "authorId is required")
  private Long authorId;
}
