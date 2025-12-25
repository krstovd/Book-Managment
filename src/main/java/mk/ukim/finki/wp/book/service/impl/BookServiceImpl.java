package mk.ukim.finki.wp.book.service.impl;

import mk.ukim.finki.wp.book.model.Author;
import mk.ukim.finki.wp.book.model.Book;
import mk.ukim.finki.wp.book.repository.AuthorRepository;
import mk.ukim.finki.wp.book.repository.BookRepository;
import mk.ukim.finki.wp.book.service.BookService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class BookServiceImpl implements BookService {

    private final BookRepository bookRepository;
    private final AuthorRepository authorRepository;

    public BookServiceImpl(BookRepository bookRepository, AuthorRepository authorRepository) {
        this.bookRepository = bookRepository;
        this.authorRepository = authorRepository;
    }

    @Override
    public List<Book> listAll() {
        return bookRepository.findAll();
    }

    @Override
    public List<Book> searchByTitle(String text) {
        return bookRepository.findByTitleContaining(text);
    }

    @Override
    public Book update(Long id, String title, String genre, double averageRating, Long authorId) {
        Optional<Book> optionalBook = bookRepository.findById(id);
        Optional<Author> optionalAuthor = authorRepository.findById(authorId);

        if(optionalBook.isPresent() && optionalAuthor.isPresent()) {
            Book book = optionalBook.get();
            book.setTitle(title);
            book.setGenre(genre);
            book.setAverageRating(averageRating);
            book.setAuthor(optionalAuthor.get());
            return bookRepository.save(book);
        }
        return null;
    }

    @Override
    public Book create(String title, String genre, double averageRating, Long authorId) {
        Optional<Author> optionalAuthor = authorRepository.findById(authorId);
        if(optionalAuthor.isPresent()) {
            Book book = new Book(title, genre, averageRating, optionalAuthor.get());
            return bookRepository.save(book);
        }
        return null;
    }

    @Override
    public Book findById(Long id) {
        return bookRepository.findById(id).orElse(null);
    }

    @Override
    public void deleteById(Long id) {
        bookRepository.deleteById(id);
    }
}
