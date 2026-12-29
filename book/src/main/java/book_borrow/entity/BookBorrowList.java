package book_borrow.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.Date;

@Entity
@Table(name = "Borrow_List")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class BookBorrowList {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long borrowId;

    @ManyToOne
    @JoinColumn(name = "bookId", nullable = false)
    private BookEntity bookId;

    @Column(nullable = false)
    private Long userId;

    private Date issueDate;
    private Date returnDate;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private BorrowStatus status;
}
