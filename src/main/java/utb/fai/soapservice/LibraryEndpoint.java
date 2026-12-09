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
import com.example.book_web_service.CreateAuthorRequest;
import com.example.book_web_service.CreateAuthorResponse;
import com.example.book_web_service.GetBookRequest;
import com.example.book_web_service.GetBookResponse;
import com.example.book_web_service.UpdateBookRequest;
import com.example.book_web_service.UpdateBookResponse;
// nutne nejdrive nadefinovat CreateBookRequest a Reponse v books.xsd aby se tridy vygenerovali a import byl funkci
import com.example.book_web_service.CreateBookRequest;
import com.example.book_web_service.CreateBookResponse;
import com.example.book_web_service.DeleteAuthorRequest;
import com.example.book_web_service.DeleteAuthorResponse;
import com.example.book_web_service.DeleteBookRequest;
import com.example.book_web_service.DeleteBookResponse;
import com.example.book_web_service.GetAuthorRequest;
import com.example.book_web_service.GetAuthorResponse;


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

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "updateBookRequest")
    @ResponsePayload
    public UpdateBookResponse updateBook(@RequestPayload UpdateBookRequest request){
        UpdateBookResponse response = new UpdateBookResponse();
        AuthorPersistent author = libraryService.getAuthor(request.getBook().getAuthorID());
        BookPersistent bookRequest = new BookPersistent(request.getBook().getTitle(), author);
        response.setBook(toBook(libraryService.updateBook(bookRequest, request.getBookId())));
        return response;
    }

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "deleteBookRequest")
    @ResponsePayload
    public DeleteBookResponse deleteBook(@RequestPayload DeleteBookRequest request){
        DeleteBookResponse response = new DeleteBookResponse();
        libraryService.deleteBook(request.getBookId());
        response.setMessage("Successfully deleted book.");
        return response;
    }

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "getAuthorRequest")
    @ResponsePayload
    public GetAuthorResponse getAuthor(@RequestPayload GetAuthorRequest request){
        GetAuthorResponse response = new GetAuthorResponse();
        response.setAuthor(toAuthor(libraryService.getAuthor(request.getAuthorId())));
        return response;
    }

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "createAuthorRequest")
    @ResponsePayload
    public CreateAuthorResponse createAuthor(@RequestPayload CreateAuthorRequest request){
        CreateAuthorResponse response = new CreateAuthorResponse();
        AuthorPersistent author = new AuthorPersistent(request.getAuthor().getName(), request.getAuthor().getSurname());
        response.setAuthor(toAuthor(libraryService.createAuthor(author)));
        return response;
    }

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "deleteAuthorRequest")
    @ResponsePayload
    public DeleteAuthorResponse deleteAuthor(@RequestPayload DeleteAuthorRequest request){
        DeleteAuthorResponse response = new DeleteAuthorResponse();
        libraryService.deleteAuthor(request.getAuthorId());
        response.setMessage("Successfully deleted author.");
        return response;
    }

    private static Book toBook(BookPersistent persistentBook){
        Book book = new Book();
        book.setId(persistentBook.getId());
        book.setTitle(persistentBook.getTitle());
        book.setAuthorID(persistentBook.getAuthorId());
        return book;
    }

    private static Author toAuthor(AuthorPersistent persistentAuthor){
        Author author = new Author();
        author.setId(persistentAuthor.getId());
        author.setName(persistentAuthor.getName());
        author.setSurname(persistentAuthor.getSurname());
        return author;
    }
}
