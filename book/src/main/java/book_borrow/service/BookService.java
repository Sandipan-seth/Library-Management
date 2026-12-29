
package book_borrow.service;

import book_borrow.dto.BookAddingDto;
import book_borrow.dto.BookDto;
import book_borrow.entity.BookEntity;
import book_borrow.entity.BookInventory;
import book_borrow.repository.BookRepository;
import book_borrow.repository.BookInventoryRepository;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class BookService {

    private final BookRepository bookRepository;
    private final BookInventoryRepository inventoryRepository;

    @Transactional
    public BookDto addBook(BookAddingDto bookAddingDto) {

        BookEntity book = new BookEntity();

        book.setName(bookAddingDto.getBookName());
        book.setAuthor(bookAddingDto.getAuthorName());

        BookEntity savedBook = bookRepository.save(book);

        BookInventory inventory = new BookInventory();

        inventory.setBookId(savedBook);
        inventory.setTotalQuantity(bookAddingDto.getTotalNumber());
        inventory.setAvailableQuantity(bookAddingDto.getTotalNumber());

        inventoryRepository.save(inventory);

        return new BookDto(
                savedBook.getName(),
                savedBook.getAuthor()
        );
    }

    public List<BookDto> getAllBook() {

        return bookRepository.findAll()
                .stream()
                .map(book -> new BookDto(
                        book.getName(),
                        book.getAuthor()
                ))
                .toList();
    }
}
