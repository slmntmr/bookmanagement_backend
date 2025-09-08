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
public class BookController {

    private final BookService bookService;

    // Yeni kitap ekleme endpoint → POST /books
    @PostMapping
    public Book addBook(@RequestBody Book book) {
        // @RequestBody → JSON veriyi Book nesnesine çevirir
        return bookService.addBook(book); // JSON olarak kaydeder ve döner
    }

    // Tüm kitapları listeleme → GET /books
    @GetMapping
    public List<Book> getAllBooks() {
        return bookService.getAllBooks(); // Veritabanındaki tüm kitaplar JSON olarak döner
    }

    // ID’ye göre kitap → GET /books/{id}
    @GetMapping("/{id}")
    public Book getBookById(@PathVariable Long id) {
        // @PathVariable → URL’deki id parametresini alır
        return bookService.getBookById(id);
    }

    // Kitap güncelleme → PUT /books/{id}
    @PutMapping("/{id}")
    public Book updateBook(@PathVariable Long id, @RequestBody Book book) {
        return bookService.updateBook(id, book);
    }

    // Kitap silme → DELETE /books/{id}
    @DeleteMapping("/{id}")
    public String deleteBook(@PathVariable Long id) {
        bookService.deleteBook(id);
        return "Book deleted successfully!";
    }
}
