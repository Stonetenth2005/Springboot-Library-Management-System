package com.example.library;

import com.example.library.model.Author;
import com.example.library.model.Book;
import com.example.library.repository.AuthorRepository;
import com.example.library.repository.BookRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.Arrays;
import java.util.List;

@Configuration
public class DataSeeder {

    @Bean
    CommandLineRunner initDatabase(AuthorRepository authorRepository, BookRepository bookRepository) {
        return args -> {
            if (authorRepository.count() > 0) return;

            // Authors
            Author a1 = Author.builder().name("George Orwell").bio("English novelist and essayist, famous for 1984 and Animal Farm.").build();
            Author a2 = Author.builder().name("J.K. Rowling").bio("British author, best known for the Harry Potter series.").build();
            Author a3 = Author.builder().name("J.R.R. Tolkien").bio("English writer, poet, philologist, and academic.").build();
            Author a4 = Author.builder().name("Ernest Hemingway").bio("American novelist and short-story writer.").build();
            Author a5 = Author.builder().name("Virginia Woolf").bio("English writer, modernist 20th-century author.").build();
            Author a6 = Author.builder().name("Mark Twain").bio("American writer and humorist.").build();
            Author a7 = Author.builder().name("Agatha Christie").bio("English writer known for detective novels.").build();
            Author a8 = Author.builder().name("Stephen King").bio("American author of horror and suspense.").build();
            Author a9 = Author.builder().name("Haruki Murakami").bio("Japanese writer of bestsellers.").build();
            Author a10 = Author.builder().name("Gabriel Garcia Marquez").bio("Colombian novelist, magical realism.").build();

            authorRepository.saveAll(Arrays.asList(a1, a2, a3, a4, a5, a6, a7, a8, a9, a10));

            // Books
            bookRepository.save(Book.builder().title("1984").genre("Dystopian").isbn("978-0451524935").author(a1).build());
            bookRepository.save(Book.builder().title("Harry Potter").genre("Fantasy").isbn("978-0439708180").author(a2).build());
            bookRepository.save(Book.builder().title("The Hobbit").genre("Fantasy").isbn("978-0547928227").author(a3).build());
            bookRepository.save(Book.builder().title("The Old Man and the Sea").genre("Fiction").isbn("978-0684801223").author(a4).build());
            bookRepository.save(Book.builder().title("To the Lighthouse").genre("Modernist").isbn("978-0156907392").author(a5).build());
            bookRepository.save(Book.builder().title("Huckleberry Finn").genre("Satire").isbn("978-0486280615").author(a6).build());
            bookRepository.save(Book.builder().title("Murder on the Orient Express").genre("Mystery").isbn("978-0062073501").author(a7).build());
            bookRepository.save(Book.builder().title("The Shining").genre("Horror").isbn("978-0307743657").author(a8).build());
            bookRepository.save(Book.builder().title("Norwegian Wood").genre("Nostalgic").isbn("978-0375701535").author(a9).build());
            bookRepository.save(Book.builder().title("One Hundred Years of Solitude").genre("Magical Realism").isbn("978-0060883287").author(a10).build());
            
            System.out.println("Database seeded with 10 authors and 10 books.");
        };
    }
}
