package org.books;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.*;

public class BookCollectionTest {
    private BookCollection library;

    @BeforeEach
    void setUp() {
        library = new BookCollection();
        library.addBook("The Hobbit");
        library.addBook("Harry Potter");
    }

    @Test
    void collection_should_not_be_null_after_instantiation() {
        assertThat(library.getBooks()).isNotNull();
    }

    @Test
    void collection_size_should_be_correct(){
        List<String> books = library.getBooks();
        assertThat(books.size()).isEqualTo(2);
    }

    @Test
    void books_should_be_in_insertion_order(){
        assertThat(library.getBooks()).containsExactly("The Hobbit", "Harry Potter");
    }

    @Test
    void should_return_correct_name_by_position(){
        assertThat(library.getBookAt(1)).isEqualTo("Harry Potter");
    }

    @Test
    void should_insert_book_at_specific_position(){
        library.addBookAt(1, "The Butterfly effect");
        assertThat(library.getBookAt(1)).isEqualTo("The Butterfly effect");
    }

    @Test
    void should_remove_book_by_title(){
        library.deleteBook("The Hobbit");
        assertThat(library.getBooks()).hasSize(1);
        assertThat(library.getBooks()).doesNotContain("The Hobbit");
    }

    @Test
    void sorted_list_should_return_books_alphabetically() {
        library.addBook("Dune");
        List<String> sorted = library.getSortedBooks();
        assertThat(sorted).containsExactly( "Dune", "Harry Potter", "The Hobbit");
    }

    @Test
    void sorted_list_should_not_modify_original_collection() {
        library.getSortedBooks();
        assertThat(library.getBooks()).containsExactly("The Hobbit", "Harry Potter");
    }

    @Test
    void should_not_allow_duplicate_titles() {
        library.addBook("The Hobbit");
        assertThat(library.getBooks()).hasSize(2);
    }
}
