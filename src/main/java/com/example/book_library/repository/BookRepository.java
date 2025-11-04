package com.example.book_library.repository;

import com.example.book_library.model.Book;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface BookRepository extends JpaRepository<Book, Long> {
    public List<Book> findByTitleContainingIgnoreCase(String title);
    public List<Book> findByAuthorContainingIgnoreCase(String author);
    public List<Book> findByGenreIgnoreCase(String genre);
    public List<Book> findAllByOrderByYearDesc();
    public List<Book> findAllByOrderByYearAsc();
}
