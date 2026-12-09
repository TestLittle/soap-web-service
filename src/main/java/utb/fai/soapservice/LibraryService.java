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
        boolean isValid = validateBook(book.getTitle(), book.getAuthor());
        if(book != null && isValid){
            this.bookRepository.save(book);
        }
        return book;
    }

    public BookPersistent updateBook(BookPersistent bookRequest, long bookId){
        boolean isValid = validateBook(bookRequest.getTitle(), bookRequest.getAuthor());
        BookPersistent book = getBook(bookId);
        if(book != null && isValid){
            book.setTitle(bookRequest.getTitle());
            book.setAuthor(bookRequest.getAuthor());
            this.bookRepository.save(book);
        }
        return book;
    }

    public void deleteBook(long bookId) {
        boolean bookExists = this.bookRepository.existsById(bookId);
        if(bookExists){
            this.bookRepository.deleteById(bookId);
        }else{
            throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        }
    }

    public AuthorPersistent createAuthor(AuthorPersistent author) {
        boolean isValid = validateAuthor(author.getName(), author.getSurname());
        if(author != null && isValid){
            this.authorRepository.save(author);
        }
        return author;
    }

    public void deleteAuthor(long authorId) {
        boolean authorExists = this.authorRepository.existsById(authorId);
        if(authorExists){
            this.authorRepository.deleteById(authorId);
        }else{
            throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        }
    }

    private boolean validateAuthor(String name, String surname){
        if(!name.isEmpty() && !surname.isEmpty() && !name.contains(" ") && !surname.contains(" ")){
            return true;
        }
        return false;
    }

    private boolean validateBook(String title, AuthorPersistent author){
        if(!title.isEmpty() && validateAuthor(author.getName(), author.getSurname())){
            return true;
        }
        return false;
    }

}
