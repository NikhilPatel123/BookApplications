package com.example.BookApplications.Service;


import com.example.BookApplications.Entity.Book;
import com.example.BookApplications.Repository.BookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class BookService {
    @Autowired
    BookRepository bookRepository;
    public Book addBook(Book book)
    {
       return bookRepository.save(book);

    }

    public Book getBookByName(String name)
    {
        return bookRepository.findByTitle(name);

    }
    public Book updateBook(Book book)
    {
        return bookRepository.save(book);

    }

    public void deleteBook(Integer id) {
        bookRepository.deleteById(id);
    }
}
