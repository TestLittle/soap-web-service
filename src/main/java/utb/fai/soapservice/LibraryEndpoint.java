package utb.fai.soapservice;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.ws.server.endpoint.annotation.Endpoint;
import org.springframework.ws.server.endpoint.annotation.PayloadRoot;
import org.springframework.ws.server.endpoint.annotation.RequestPayload;
import org.springframework.ws.server.endpoint.annotation.ResponsePayload;

import utb.fai.soapservice.Model.AuthorPersistent;
import utb.fai.soapservice.Model.BookPersistent;

import com.example.book_web_service.Author;
import com.example.book_web_service.Book;

import com.example.book_web_service.GetBookRequest;
import com.example.book_web_service.GetBookResponse;
import com.example.book_web_service.UpdateBookRequest;
// nutne nejdrive nadefinovat CreateBookRequest a Reponse v books.xsd aby se tridy vygenerovali a import byl funkci
import com.example.book_web_service.CreateBookRequest;
import com.example.book_web_service.CreateBookResponse;


@Endpoint
public class LibraryEndpoint {
    private static final String NAMESPACE_URI = "http://example.com/book-web-service";

    @Autowired
    private LibraryService libraryService;

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "getBookRequest")
    @ResponsePayload
    public GetBookResponse getBook(@RequestPayload GetBookRequest request) {
        GetBookResponse response = new GetBookResponse();
        response.setBook(toBook(libraryService.getBook(request.getBookId())));
        return response;
    }

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "createBookRequest")
    @ResponsePayload
    public CreateBookResponse createBook(@RequestPayload CreateBookRequest request) {
        AuthorPersistent authorP = libraryService.getAuthor(request.getBook().getAuthorID());
        CreateBookResponse response = new CreateBookResponse();
        BookPersistent bookP = new BookPersistent(request.getBook().getTitle(), authorP);
        response.setBook(toBook(libraryService.createBook(bookP)));
        return response;
    }

    // TODO: define this requests updateBookRequest, deleteBookRequest, getAuthorRequest, createAuthorRequest, deleteAuthorRequest
    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "updateBookRequest")
    @ResponsePayload
    public UpdateBookRequest updateBook(@RequestPayload UpdateBookRequest request){
        AuthorPersistent authorP = libraryService.getAuthor(request.getBook().getAuthorID());
        BookPersistent bookP = new BookPersistent(request.getBook().getTitle(), authorP);
        UpdateBookRequest response = new UpdateBookRequest();
        response.setBook(toBook(libraryService.updateBook(bookP)));
        return response;
    }

    private static Book toBook(BookPersistent persistentBook){
        Book book = new Book();
        book.setId(persistentBook.getId());
        book.setTitle(persistentBook.getTitle());
        book.setAuthorID(persistentBook.getAuthorId());
        return book;
    }
}
