package com.example.BookApplication.Service;

import com.example.BookApplication.Entity.Book;
import com.example.BookApplication.Repository.BookRepository;
import org.jspecify.annotations.Nullable;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class BookService {
    @Autowired
    BookRepository bookRepository;
    public Book addBook(Book book) {
        return bookRepository.save(book);
    }

    public Book getBookbyName(String name) {
       return bookRepository.findByTitle(name);
    }

    public Book getBookbyId(Integer id ){
        Optional<Book> book = bookRepository.findById(id);
        if(book.isPresent()){
            return book.get();

        }else{
            return null;
        }


    }

//    public Book getBookByIdAndGenre(Integer id, String genre) {
//
//        Book book = bookRepository.findById(id)
//                .orElseThrow(() -> new RuntimeException("Book not found with id: " + id));
//
//        // Business logic here
//        if (genre != null && !genre.equalsIgnoreCase(book.getGenre())) {
//            throw new RuntimeException("Book not found for given genre");
//        }
//
//        return book;
//    }


    public Book updateBook(Book book) {
        return bookRepository.save(book);
    }

    public ResponseEntity<Book> updatebook(Book result) {
        return ResponseEntity.ok(bookRepository.save(result));
    }

    public String deleteBook(Integer id) {
        if (bookRepository.findById(id).isPresent()) {
            bookRepository.deleteById(id);
            return "Book deleted successfully";
        }

//    public String deleteBook(Integer id){
//        if(bookRepository.findById(id).isPresent()){
//            bookRepository.deleteById(id);
//            return "Book deleted successfully";
//        }else{
//            return "Book not found with id: " + id + "";
//        }
        return "Book not found with id: " + id + "";
    }


    public  Book getById(Integer id) {
        Optional<Book> book = bookRepository.findById(id);
        if(book.isPresent()){
            return book.get();

        }else{
            return null;
        }
    }
}
