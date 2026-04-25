package com.example.bookdemoca231.Service;

import com.example.bookdemoca231.Model.Book;
import com.example.bookdemoca231.Model.BookRecord;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class BookService {
    //fake db - Map
    private Map<Long , BookRecord> books = new ConcurrentHashMap<>();

    private AtomicLong autoId = new AtomicLong();

    //operations
    public Collection<BookRecord> getBooks(){
        return books.values();
    }

    public BookRecord getBookById(Long id){
        return books.get(id);
    }
    public void addBook(BookRecord book){
        Long id = book.id() != null ?
                book.id() :
                autoId.incrementAndGet();
//        book.setId(id);
     new BookRecord(id , book.title(), book.author());
        books.put(id, book);
//        books.putIfAbsent(id, book);
        System.out.println(id);
    }

    public void deleteBook(Long id){
        books.remove(id);
    }
    public void updateBook(Long id , BookRecord newBook){
      books.computeIfPresent(id , (key , oldValue) -> {
//              oldValue.setId(id);
//              oldValue.setTitle(newBook.getTitle() != null ?
//                      newBook.getTitle() :
//                      oldValue.getTitle());
//              oldValue.setAuthor(newBook.getAuthor() != null?
//                      newBook.getAuthor() :
//                      oldValue.getAuthor());
          new BookRecord(oldValue.id(), newBook.title(), newBook.author());
        return  oldValue;
      });
    }
}
