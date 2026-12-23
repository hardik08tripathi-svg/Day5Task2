package com.library;

import static org.junit.jupiter.api.Assertions.*;
import java.util.NoSuchElementException;
import org.junit.jupiter.api.Test;

class LibraryTest {
    @Test void borrowAndReturn() {
        Book book = new Book("B1", "Java");
        book.borrow("Asha");
        assertFalse(book.isAvailable());
        book.giveBack();
        assertTrue(book.isAvailable());
    }

    @Test void rejectsBadActions() {
        Book book = new Book("B1", "Java");
        assertThrows(IllegalStateException.class, book::giveBack);
        assertThrows(IllegalArgumentException.class, () -> book.borrow("  "));
        book.borrow("Asha");
        assertThrows(IllegalStateException.class, () -> book.borrow("Ravi"));
    }

    @Test void rejectsDuplicateAndUnknownIds() {
        Library library = new Library();
        library.add(new Book("B1", "Java"));
        assertThrows(IllegalArgumentException.class, () -> library.add(new Dvd("B1", "Film")));
        assertThrows(NoSuchElementException.class, () -> library.find("X9"));
    }

    @Test void loanPeriodDependsOnType() {
        LibraryItem book = new Book("B1", "Java"), dvd = new Dvd("D1", "Film");
        assertEquals(14, book.loanDays());
        assertEquals(7, dvd.loanDays());
    }
}
