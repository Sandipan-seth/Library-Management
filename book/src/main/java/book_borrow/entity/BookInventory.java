package book_borrow.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "Book_Inventory")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class BookInventory {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long inventoryId;

    @OneToOne
    @JoinColumn(name = "bookId", nullable = false, unique = true)
    private BookEntity bookId;
    private int totalQuantity;
    private int availableQuantity;
}
