package com.jwp.uts.uts_Tandarajawzen.controller;

import com.jwp.uts.uts_Tandarajawzen.model.Book;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/books")
public class BookController {

    private final List<Book> books = new ArrayList<>();
    private int currentId = 1;

    // GET /books → Menampilkan semua data
    @GetMapping
    public List<Book> getAllBooks() {
        return books;
    }

    // POST /books → Menambahkan data baru
    @PostMapping
    public ResponseEntity<?> addBook(@RequestBody Book book) {

        // Validasi: tidak boleh kosong/null
        if (book.getTitle() == null || book.getTitle().isEmpty() ||
            book.getAuthor() == null || book.getAuthor().isEmpty() ||
            book.getPrice() == null) {

            return ResponseEntity.badRequest().body("All fields (title, author, price) must be filled!");
        }

        // Generate ID otomatis
        book.setId(currentId++);
        books.add(book);

        return ResponseEntity.ok(book);
    }

    // PUT /books/{id} → Update data berdasarkan ID
    @PutMapping("/{id}")
    public ResponseEntity<?> updateBook(@PathVariable int id, @RequestBody Book updatedBook) {

        for (Book book : books) {
            if (book.getId() == id) {

                // Validasi input
                if (updatedBook.getTitle() == null || updatedBook.getTitle().isEmpty() ||
                    updatedBook.getAuthor() == null || updatedBook.getAuthor().isEmpty() ||
                    updatedBook.getPrice() == null) {

                    return ResponseEntity.badRequest().body("All fields (title, author, price) must be filled!");
                }

                book.setTitle(updatedBook.getTitle());
                book.setAuthor(updatedBook.getAuthor());
                book.setPrice(updatedBook.getPrice());
                return ResponseEntity.ok(book);
            }
        }

        return ResponseEntity.status(404).body("Book not found");
    }
}
