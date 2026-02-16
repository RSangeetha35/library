package com.example.library.controller;

import com.example.library.entity.Book;
import com.example.library.service.LibraryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/books")
public class LibraryController {

    @Autowired
    private LibraryService libraryService;

    @GetMapping("/test")
    public String test() {
        return "Library Application is running successfully!";
    }

    @GetMapping
    public List<Book> getAllBooks() {
        return libraryService.getAllBooks();
    }

    @GetMapping("/{id}")
    public Book getBookById(@PathVariable Long id) {
        return libraryService.getBookById(id);
    }

    @PostMapping
    public Book addBook(@RequestBody Book book) {
        return libraryService.saveBook(book);
    }

    @DeleteMapping("/{id}")
    public String deleteBook(@PathVariable Long id) {
        libraryService.deleteBook(id);
        return "Book deleted successfully!";
    }

    @PostMapping("/issue")
    public String issueBook(@RequestParam Long memberId,
                            @RequestParam Long bookId) {
        return libraryService.issueBook(memberId, bookId);
    }

    @PostMapping("/return")
    public String returnBook(@RequestParam Long recordId) {
        return libraryService.returnBook(recordId);
    }

    @PostMapping("/payFine")
    public String payFine(@RequestParam Long memberId,
                          @RequestParam double amount) {
        return libraryService.payFine(memberId, amount);
    }
}
