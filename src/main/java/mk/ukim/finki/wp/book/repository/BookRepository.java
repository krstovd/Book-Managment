package mk.ukim.finki.wp.book.repository;

import mk.ukim.finki.wp.book.model.Book;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

//public interface BookRepository {
//    List<Book> findAll();
//    List<Book> searchByTitle(String text);
//    Book save(Book book);
//
//    Book findById(Long id);
//    void deleteById(Long id);
//
//}

public interface BookRepository extends JpaRepository<Book, Long> {
    List<Book> findAllByAuthor_Id(Long author_id);
    List<Book> findByTitleContaining(String title);
}
