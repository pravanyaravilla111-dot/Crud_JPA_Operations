package com.example.BookApplication.Controller;

import com.example.BookApplication.Entity.Book;
import com.example.BookApplication.Repository.BookRepository;
import com.example.BookApplication.Service.BookService;
import com.example.BookApplication.dto.BookRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("book")
public class BookController {
    private BookService bookService;
    private BookRepository bookRepository;

    public void bookController(BookService bookService,BookRepository bookRepository){
        this.bookService = bookService;
        this.bookRepository = bookRepository;
    }

    @PostMapping("/saveBook")
    public ResponseEntity<Book> addBook(@RequestBody Book book){
        Book savedBook = bookService.addBook(book);
        return ResponseEntity.ok(savedBook);

    }

    @GetMapping("/getBook/{bookname}")
    public ResponseEntity<Book> getBookbyName(@PathVariable("bookname") String name){
        final Book bookbyname = bookService.getBookbyName(name);
        return ResponseEntity.ok(bookbyname);
    }

    @GetMapping("/getBook")
    public ResponseEntity<Book> getBookbyid(@RequestParam Integer id){
        final Book bookbyid = bookService.getBookbyId(id);
        return ResponseEntity.ok(bookService.getById(id));
    }
//@GetMapping("/books/{id}")
//public ResponseEntity<Book> getBookByIdAndGenre(
//        @PathVariable Integer id,
//        @RequestParam(required = false) String genre) {
//
//    Book book = bookService.getBookByIdAndGenre(id, genre);
//    return ResponseEntity.ok(book);
//}
    @PutMapping ("/updateBook")
    public ResponseEntity<Book> updateBook( @RequestBody Book book){
        Book updateBook = bookService.updateBook(book);
        return ResponseEntity.ok(updateBook);

    }

    @PutMapping("/updatebook/{id}")
    public ResponseEntity<Book> updatebook(@PathVariable Integer id,@RequestBody BookRequest bookRequest){

        Optional<Book> book = bookRepository.findById(id);

        if(book.isPresent()){
            Book result = new Book(id,bookRequest.getTitle(),bookRequest.getAuthor(),bookRequest.getGenre());
            return bookService.updatebook(result);
        }else{
            return ResponseEntity.notFound().build();
        }

    }
    @DeleteMapping("/deletebook/{id}")
    public ResponseEntity<String> deletebook(@PathVariable Integer id){
        String deleteBook = bookService.deleteBook(id);
        return ResponseEntity.ok(deleteBook);

    }
//
//    @DeleteMapping("/deletebook/{id}")
//    public ResponseEntity<String> deleteBook(@PathVariable Integer id){
//        String result = bookService.deleteBook(id);
//        return ResponseEntity.ok(result);
//    }

//    @DeleteMapping("/deletebook/{id}")
//    public ResponseEntity<String> deleteBook(@PathVariable Integer id){
//        Optional<Book> book = bookRepository.findById(id);
//        if(book.isPresent()){
//            bookService.deleteBook(book);
//            return ResponseEntity.ok("Book deleted successfully");
//        }else{
//            return ResponseEntity.notFound().build();
//        }
//    }
}
