package com.library.controller;

import com.library.model.Book;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@RestController
public class LibraryController {
    private List<Book> books = new ArrayList<>(Arrays.asList(
            new Book(1, "book1", "book1author"),
            new Book(2, "book2", "book2author")
    ));

    @GetMapping("/welcome")
    public String welcome() {
        return "Welcome to Online Library System";
    }

    @GetMapping("/count")
    public int count() {
        return books.size();
    }

    @GetMapping("/price")
    public double price() {
        return 500.00;
    }

    @GetMapping("/books")
    public List<String> getBookTitles() {
        return books.stream().map(Book::getTitle).toList();
    }

    @GetMapping("/books/{id}")
    public String getBookDetails(@PathVariable int id) {
        return books.stream()
                .filter(b -> b.getId() == id)
                .findFirst()
                .map(b -> "Book Id: " + b.getId() + ", Title: " + b.getTitle() + ", Author: " + b.getAuthor())
                .orElse("Book not found");
    }

    @GetMapping("/search")
    public String search(@RequestParam String title) {
        return "Searching for book with title: " + title;
    }

    @GetMapping("/author/{bookname}")
    public String author(@PathVariable String bookname) {
        return books.stream()
                .filter(b -> b.getTitle().equalsIgnoreCase(bookname))
                .findFirst()
                .map(b -> "The author of " + b.getTitle() + " is " + b.getAuthor())
                .orElse("Author not found");
    }

    @PostMapping("/addbook")
    public String addBook(@RequestBody Book book) {
        books.add(book);
        return "Book added successfully";
    }

    @GetMapping("/viewbooks")
    public List<Book> viewBooks() {
        return books;
    }
}
