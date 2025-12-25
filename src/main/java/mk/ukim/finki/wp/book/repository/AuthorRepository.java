package mk.ukim.finki.wp.book.repository;

import mk.ukim.finki.wp.book.model.Author;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

//public interface AuthorRepository {
//    List<Author> findAll();
//    Author findById(Long id);
//    Author save(Author author);
//}


public interface AuthorRepository  extends JpaRepository<Author,Long> {

}