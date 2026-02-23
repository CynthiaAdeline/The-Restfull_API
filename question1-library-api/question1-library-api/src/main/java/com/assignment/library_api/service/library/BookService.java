package com.assignment.library_api.service.library;

import com.assignment.library_api.model.library.Book;
import com.assignment.library_api.repository.library.BookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class BookService {

    @Autowired
    private BookRepository bookRepository;

    public List<Book> getAllBooks() {
        return bookRepository.findAll();
    }

    public Optional<Book> getBookById(Long id) {
        return bookRepository.findById(id);
    }

    public List<Book> searchByTitle(String title) {
        return bookRepository.findByTitleContainingIgnoreCase(title);
    }

    public String saveBook(Book book) {
        if (bookRepository.existsByIsbn(book.getIsbn())) {
            return "Book with this ISBN already exists";
        }
        bookRepository.save(book);
        return "Book saved successfully";
    }

    public String deleteBook(Long id) {
        if (bookRepository.existsById(id)) {
            bookRepository.deleteById(id);
            return "Book deleted successfully";
        }
        return "Book not found";
    }
}