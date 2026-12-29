package book_borrow.controller;

import book_borrow.dto.BookAddingDto;
import book_borrow.dto.BookDto;
import book_borrow.service.BookService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.repository.query.Param;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/books")
@RequiredArgsConstructor
public class BookController {

    private final BookService bookService;

    @PostMapping("/addBook")
    public ResponseEntity<BookDto> addBook(
            @RequestBody BookAddingDto bookAddingDto) {

        BookDto savedBook = bookService.addBook(bookAddingDto);

        return new ResponseEntity<>(savedBook, HttpStatus.CREATED);
    }


    @GetMapping("getAllBooks")
    public ResponseEntity<List<BookDto>> getAllBook() {

        List<BookDto> books = bookService.getAllBook();

        return ResponseEntity.ok(books);
    }

    @GetMapping("/{bookId}")
    public ResponseEntity<BookDto> getBook(
            @PathVariable Long bookId) {

        return ResponseEntity.ok(bookService.getBook(bookId));
    }

    @DeleteMapping("/{bookId}")
    public ResponseEntity<String> deleteBook(
            @PathVariable Long bookId) {
        bookService.deleteBook(bookId);
        return ResponseEntity.ok("Deleted Successfully");
    }
}