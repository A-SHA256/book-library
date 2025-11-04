package com.example.book_library.controller;

import com.example.book_library.model.Book;
import com.example.book_library.service.BookService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/book_library")
public class BookController {
    private final BookService bookService;
    public BookController(BookService bookService) {
        this.bookService = bookService;
    }

    @GetMapping
    public List<Book> getAllBooks() {
        return bookService.getAllBooks();
    }

    @GetMapping("/{id}")
    public Book getBookById(@PathVariable Long id) {
        return bookService.getBookById(id);
    }

    @GetMapping("/search")
    public List<Book> searchBooks(
            @RequestParam(value = "author", required = false) String author,
            @RequestParam(value = "title", required = false) String title,
            @RequestParam(value = "asc", required = false, defaultValue = "true") boolean asc,
            @RequestParam(value = "genre", required = false) String genre
    )
    {
        if(author != null) {
            return bookService.getBooksByAuthor(author);
        } else if(title != null) {
            return bookService.getBooksByTitle(title);
        } else if(genre != null) {
            return bookService.getBooksByGenre(genre);
        } else if(asc) {
            return bookService.sortByYear(true);
        } else {
            return bookService.sortByYear(false);
        }
    }

    @PostMapping
    public Book createBook(@RequestBody Book book) {
        return bookService.saveBook(book);
    }

    @PutMapping("/{id}")
    public Book updateBook(@PathVariable Long id, @RequestBody Book book) {
        return bookService.updateBook(id, book);
    }

    @DeleteMapping("/{id}")
    public void deleteBook(@PathVariable Long id) {
        bookService.deleteBook(id);
    }
}
