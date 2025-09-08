package com.example.bookmanagement.service;

import com.example.bookmanagement.entity.Book;
import com.example.bookmanagement.repository.BookRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

// @Service → Spring’in bu sınıfı "service katmanı" olarak tanımasını sağlar
@Service
@RequiredArgsConstructor // Constructor injection ile bağımlılıkları otomatik ekler
public class BookService {

    private final BookRepository bookRepository; // Repository’ye erişim

    // Yeni kitap ekleme
    public Book addBook(Book book) {
        // bookRepository.save → veritabanına ekler ve eklenen nesneyi döndürür
        return bookRepository.save(book);
    }

    // Tüm kitapları listeleme
    public List<Book> getAllBooks() {
        // findAll() → veritabanındaki tüm kitapları getirir
        return bookRepository.findAll();
    }

    // ID’ye göre kitap bulma
    public Book getBookById(Long id) {
        // findById → Optional döner, eğer yoksa exception fırlatır
        return bookRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Book not found with id: " + id));
    }

    // Kitap güncelleme
    public Book updateBook(Long id, Book bookDetails) {
        Book book = getBookById(id); // Önce veritabanından mevcut kitabı alıyoruz
        // Alanları güncelliyoruz
        book.setTitle(bookDetails.getTitle());
        book.setAuthor(bookDetails.getAuthor());
        book.setSummary(bookDetails.getSummary());
        book.setPages(bookDetails.getPages());
        book.setPublishYear(bookDetails.getPublishYear());
        // Güncellenmiş kitabı tekrar kaydediyoruz
        return bookRepository.save(book);
    }

    // Kitap silme
    public void deleteBook(Long id) {
        bookRepository.deleteById(id); // ID’ye göre kitabı siler
    }
}
