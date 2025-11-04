package com.example.book_library.service;

import com.example.book_library.model.Book;
import com.example.book_library.repository.BookRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookService {
    private final BookRepository bookRepository;
    public BookService(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    public List<Book> getAllBooks() {
        return bookRepository.findAll();
    }

    public Book getBookById(Long id) {
        return bookRepository.findById(id).orElse(null);
    }

    public void deleteBook(Long id) {
        bookRepository.deleteById(id);
    }

    public Book saveBook(Book book) {
        return bookRepository.save(book);
    }

    public Book updateBook(Long id, Book upBook) {
        Book b = getBookById(id);
        if (b != null) {
            b.setTitle(upBook.getTitle());
            b.setAuthor(upBook.getAuthor());
            b.setYear(upBook.getYear());
            b.setGenre(upBook.getGenre());
            bookRepository.save(b);
        }
        return b;
    }

    public List<Book> getBooksByTitle(String title) {
        return bookRepository.findByTitleContainingIgnoreCase(title);
    }
    public List<Book> getBooksByAuthor(String author) {
        return bookRepository.findByAuthorContainingIgnoreCase(author);
    }
    public List<Book> getBooksByGenre(String genre) {
        return bookRepository.findByGenreIgnoreCase(genre);
    }
    public List<Book> sortByYear(boolean asc) {
        return asc ? bookRepository.findAllByOrderByYearAsc() : bookRepository.findAllByOrderByYearDesc();
    }
}
