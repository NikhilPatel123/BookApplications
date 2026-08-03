package com.example.BookApplications.Controller;

import com.example.BookApplications.Entity.Book;
import com.example.BookApplications.Service.BookService;
import org.apache.coyote.Response;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/book/v1")
public class BookController {

    private final BookService bookService;

    @Autowired
    public BookController(BookService bookService) {
        this.bookService = bookService;
    }

    @GetMapping("/test")
    public String test() {
        return "API Working";
    }

    @PostMapping("/addBook")
    public ResponseEntity<Book> addBook(@RequestBody Book book)
    {
        Book savedbook=bookService.addBook(book);
        return ResponseEntity.ok(savedbook);
    }

    @GetMapping("/getBook/{bookName}")
    public ResponseEntity<Book> getBookByName(@RequestParam("bookName") String name)
    {
      final Book bookbyname= bookService.getBookByName(name);
      return ResponseEntity.ok(bookbyname);
    }

    @PutMapping("/updateBook")
    public ResponseEntity<Book> updateBook(@RequestBody Book book)
    {
        Book updatebook=bookService.updateBook(book);
        return ResponseEntity.ok(updatebook);
    }

    @DeleteMapping("/deleteBook/{d}")
    public ResponseEntity<Book> deleteBook(@RequestParam("id") Integer id)
    {
        bookService.deleteBook(id);
        return ResponseEntity.ok().build();
    }
}
