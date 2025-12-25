//package mk.ukim.finki.wp.book.repository.impl;
//
//import mk.ukim.finki.wp.book.bootstrap.DataHolder;
//import mk.ukim.finki.wp.book.model.Author;
//import mk.ukim.finki.wp.book.repository.AuthorRepository;
//import org.springframework.stereotype.Repository;
//
//import java.util.List;
//
//@Repository
//public class InMemoryAuthorRepository implements AuthorRepository {
//
//    @Override
//    public List<Author> findAll() {
//        return DataHolder.authors;
//    }
//
//    @Override
//    public Author findById(Long id) {
//        return DataHolder.authors.stream()
//                .filter(a -> a.getId().equals(id))
//                .findFirst()
//                .orElse(null);
//    }
//
//    @Override
//    public Author save(Author author) {
//        DataHolder.authors.add(author);
//        return author;
//    }
//}
