package mk.ukim.finki.wp.book.service;

import mk.ukim.finki.wp.book.model.Author;
import java.util.List;

public interface AuthorService {
    List<Author> findAll();
}
