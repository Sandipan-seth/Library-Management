package book_borrow.repository;

import book_borrow.entity.BookInventory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BookInventoryRepository
        extends JpaRepository<BookInventory, Long> {
}