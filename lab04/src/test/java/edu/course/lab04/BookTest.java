package edu.course.lab04;

import org.junit.jupiter.api.Test;
import java.util.HashMap;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

public class BookTest {

    @Test
    void booksWithSameIsbnShouldBeEqual() {
        Book book1 = new Book("978-123", "Java");
        Book book2 = new Book("978-123", "Advanced Java");

        assertEquals(book1, book2);
    }

    @Test
    void booksWithDifferentIsbnShouldNotBeEqual() {
        Book book1 = new Book("978-123", "Java");
        Book book2 = new Book("978-456", "Java");

        assertNotEquals(book1, book2);
    }

    @Test
    void hashmapShouldFindBookByEqualKey() {
        Book book1 = new Book("978-123", "Java");
        Book book2 = new Book("978-123", "Advanced Java");

        Map<Book, String> library = new HashMap<>();
        library.put(book1, "Available");

        assertEquals("Available", library.get(book2));
    }
}
