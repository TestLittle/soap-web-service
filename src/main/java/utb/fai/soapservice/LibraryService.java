package utb.fai.soapservice;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import utb.fai.soapservice.Model.AuthorPersistent;
import utb.fai.soapservice.Model.BookPersistent;
import utb.fai.soapservice.Repository.AuthorRepository;
import utb.fai.soapservice.Repository.BookRepository;

/**
 * Servis obsahujici aplikacni logiky pro praci s daty (knihy a autori)
 */
@Service
public class LibraryService {

    @Autowired
    private BookRepository bookRepository;

    @Autowired
    private AuthorRepository authorRepository;

    public AuthorPersistent getAuthor(long authorId) {
        return this.authorRepository.findById(authorId).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
    }

    public BookPersistent getBook(long bookId) {
        return this.bookRepository.findById(bookId).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
    }

    public BookPersistent createBook(BookPersistent book) {
        if(book != null){
            this.bookRepository.save(book);
        }
        return book;
    }

    public BookPersistent updateBook(BookPersistent book){
        if(book != null){
            this.bookRepository.save(book);
        }
        return book;
    }

    public void deleteBook(long bookId) {
        this.bookRepository.deleteById(bookId);
    }

    public AuthorPersistent createAuthor(AuthorPersistent author) {
        if(author != null){
            this.authorRepository.save(author);
        }
        return author;
    }

    public void deleteAuthor(long authorId) {
        this.authorRepository.deleteById(authorId);
    }

}
