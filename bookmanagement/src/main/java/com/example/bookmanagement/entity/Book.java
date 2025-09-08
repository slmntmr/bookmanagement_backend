package com.example.bookmanagement.entity;

import jakarta.persistence.*;
import lombok.*;

// @Entity → Bu sınıfın veritabanında bir tablo olarak saklanacağını belirtir
@Entity
@Data               // Lombok ile getter/setter, toString, equals vb otomatik eklenir
@AllArgsConstructor // Tüm argümanlı constructor oluşturur
@NoArgsConstructor  // Parametresiz constructor oluşturur
@Builder            // Nesneleri kolayca oluşturmak için builder pattern
public class Book {

    // @Id → Bu alan tablodaki birincil anahtardır
    // @GeneratedValue → ID otomatik artacak, manuel vermene gerek yok
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Kitap başlığı
    private String title;

    // Yazar adı
    private String author;

    // Kitap özeti
    private String summary;

    // Sayfa sayısı
    private int pages;

    // Yayın yılı
    private int publishYear;
}
