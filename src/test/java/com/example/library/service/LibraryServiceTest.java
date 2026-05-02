package com.example.library.service;

import com.example.library.model.Author;
import com.example.library.model.Book;
import com.example.library.repository.AuthorRepository;
import com.example.library.repository.BookRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class LibraryServiceTest {

    @Mock
    private AuthorRepository authorRepository;

    @Mock
    private BookRepository bookRepository;

    @InjectMocks
    private LibraryService libraryService;

    @Test
    public void testSaveAuthor() {
        Author author = Author.builder().name("Test Author").bio("Test Bio").build();
        when(authorRepository.save(any(Author.class))).thenReturn(author);

        Author saved = libraryService.saveAuthor(author);
        assertNotNull(saved);
        assertEquals("Test Author", saved.getName());
        verify(authorRepository, times(1)).save(author);
    }

    @Test
    public void testGetBookById() {
        Book book = Book.builder().id(1L).title("Test Book").build();
        when(bookRepository.findById(1L)).thenReturn(Optional.of(book));

        Optional<Book> found = libraryService.getBookById(1L);
        assertTrue(found.isPresent());
        assertEquals("Test Book", found.get().getTitle());
    }

    @Test
    public void testSaveBookWithoutAuthorThrowsException() {
        Book book = Book.builder().title("No Author").build();
        assertThrows(RuntimeException.class, () -> {
            libraryService.saveBook(book);
        });
    }
}
