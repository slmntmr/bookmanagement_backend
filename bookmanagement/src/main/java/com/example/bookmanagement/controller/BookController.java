package com.example.bookmanagement.controller;

import com.example.bookmanagement.entity.Book;
import com.example.bookmanagement.service.BookService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

// @RestController → Bu sınıf HTTP isteği alır ve JSON veri döndürür
@RestController
@RequestMapping("/books") // Tüm endpointler /books ile başlar
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:3000") // frontend portun
public class BookController {

    private final BookService bookService;

    // Yeni kitap ekleme endpoint → POST /books
    @PostMapping("/add") //http://localhost:8080/books/add
    public Book addBook(@RequestBody Book book) {
        // @RequestBody → JSON veriyi Book nesnesine çevirir
        return bookService.addBook(book); // JSON olarak kaydeder ve döner
    }

    // Tüm kitapları listeleme → GET /books
    @GetMapping("/getAll") // http://localhost:8080/books/getAll
    public List<Book> getAllBooks() {
        return bookService.getAllBooks(); // Veritabanındaki tüm kitaplar JSON olarak döner
    }

    // ID’ye göre kitap → GET /books/{id}
    @GetMapping("/getById/{id}") // http://localhost:8080/books/getById/1
    public Book getBookById(@PathVariable Long id) {
        // @PathVariable → URL’deki id parametresini alır
        return bookService.getBookById(id);
    }

    // Kitap güncelleme → PUT /books/{id}
    @PutMapping("/update/{id}") // http://localhost:8080/books/update/1
    public Book updateBook(@PathVariable Long id, @RequestBody Book book) {
        return bookService.updateBook(id, book);
    }

    // Kitap silme → DELETE /books/{id}
    @DeleteMapping("/deleteById/{id}") // http://localhost:8080/books/deleteById/1
    public String deleteBook(@PathVariable Long id) {
        bookService.deleteBook(id);
        return "Book deleted successfully!";
    }
}