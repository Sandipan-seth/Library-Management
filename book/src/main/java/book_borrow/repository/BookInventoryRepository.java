package book_borrow.repository;

import book_borrow.entity.BookEntity;
import book_borrow.entity.BookInventory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface BookInventoryRepository
        extends JpaRepository<BookInventory, Long> {
    Optional<BookInventory> findByBookId(BookEntity bookId);
}