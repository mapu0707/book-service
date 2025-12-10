package com.devsenior.bookservice.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.devsenior.bookservice.model.Book;
import com.devsenior.bookservice.service.BookService;

@RestController
@RequestMapping("/api/books")
public class BookController {

    @Autowired
    private BookService bookService;

    @GetMapping // GET /api/books
    public List<Book> getAll(){
        return bookService.findAll();
    }
    @GetMapping("/{isbn}") // GET /api/books/123456
    public Book getByIsbn(@PathVariable String isbn){
        return bookService.findById(isbn);
    }
    @PostMapping // POST /api/books -> Body
    public Book newBook(@RequestBody Book book){
        return bookService.create(book);
    }
    @PutMapping("/{isbn}") // POST /api/books/123456 -> Body
    public Book updateBook(@PathVariable String isbn, @RequestBody Book book){
        return bookService.update(isbn, book);
    }
    @DeleteMapping("/{isbn}")
    public void deleteBook(@PathVariable String isbn){
        bookService.delete(isbn);
    }
}
