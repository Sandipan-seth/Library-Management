package book_borrow.entity;

import jakarta.persistence.*;

import java.util.Date;

@Entity
@Table(name = "Borrow_List")
public class BookBorrowList {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long borrowId;

    @ManyToOne
    @JoinColumn(name = "bookId", nullable = false)
    private BookEntity bookId;

    @Column(nullable = false)
    private long userId;

    private Date issueDate;
    private Date returnDate;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private BorrowStatus status;
}
