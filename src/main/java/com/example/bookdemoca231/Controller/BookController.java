package com.example.bookdemoca231.Controller;


import com.example.bookdemoca231.Model.Book;
import com.example.bookdemoca231.Model.BookRecord;
import com.example.bookdemoca231.Service.BookService;
import org.springframework.web.bind.annotation.*;

import java.util.Collection;

@RestController
@RequestMapping("/books")
public class BookController {
    private final BookService service;

    public BookController(BookService service) {
        this.service = service;
    }
    //getAllbooks
    @GetMapping("/all")
    public Collection<BookRecord> getBooks(){
        return service.getBooks();
    }

    //getbook by id
    @GetMapping("{id}")
    public BookRecord getBookById(@PathVariable Long id){
        return service.getBookById(id);
    }
    @PostMapping
    public void saveBook(@RequestBody BookRecord book){
        service.addBook(book);
    }

    @PutMapping("{id}")
    public void updateBook(@PathVariable Long id ,
                           @RequestBody BookRecord newBook){
        service.updateBook(id, newBook);
    }

    @DeleteMapping("{id}")
    public void deleteBook(@PathVariable Long id){
        service.deleteBook(id);
    }
}
