package book_borrow.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@AllArgsConstructor
@Getter
@Setter
@ToString
public class BookDto {
    private String bookName;
    private String authorName;
    private int availableQuantity;
}
