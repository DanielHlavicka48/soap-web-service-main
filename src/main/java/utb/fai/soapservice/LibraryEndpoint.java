package utb.fai.soapservice;

import org.springframework.ws.server.endpoint.annotation.*;
import com.example.book_web_service.*;
import utb.fai.soapservice.Model.AuthorPersistent;
import utb.fai.soapservice.Model.BookPersistent;

@Endpoint
public class LibraryEndpoint {
    private static final String NAMESPACE_URI = "http://example.com/book-web-service";
    private final LibraryService libraryService;

    public LibraryEndpoint(LibraryService libraryService) {
        this.libraryService = libraryService;
    }

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "getBookRequest")
    @ResponsePayload
    public GetBookResponse getBook(@RequestPayload GetBookRequest request) {
        GetBookResponse response = new GetBookResponse();
        response.setBook(toSoap(libraryService.getBook(request.getBookId())));
        return response;
    }

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "createBookRequest")
    @ResponsePayload
    public CreateBookResponse createBook(@RequestPayload CreateBookRequest request) {
        CreateBookResponse response = new CreateBookResponse();
        response.setBook(toSoap(libraryService.createBook(toEntity(request.getBook()))));
        return response;
    }

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "updateBookRequest")
    @ResponsePayload
    public UpdateBookResponse updateBook(@RequestPayload UpdateBookRequest request) {
        UpdateBookResponse response = new UpdateBookResponse();
        response.setBook(toSoap(libraryService.updateBook(request.getBookId(), toEntity(request.getBook()))));
        return response;
    }

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "deleteBookRequest")
    @ResponsePayload
    public DeleteBookResponse deleteBook(@RequestPayload DeleteBookRequest request) {
        DeleteBookResponse response = new DeleteBookResponse();
        libraryService.deleteBook(request.getBookId());
        response.setMessage("Book deleted successfully");
        return response;
    }

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "getAuthorRequest")
    @ResponsePayload
    public GetAuthorResponse getAuthor(@RequestPayload GetAuthorRequest request) {
        GetAuthorResponse response = new GetAuthorResponse();
        response.setAuthor(toSoap(libraryService.getAuthor(request.getAuthorId())));
        return response;
    }

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "createAuthorRequest")
    @ResponsePayload
    public CreateAuthorResponse createAuthor(@RequestPayload CreateAuthorRequest request) {
        CreateAuthorResponse response = new CreateAuthorResponse();
        response.setAuthor(toSoap(libraryService.createAuthor(toEntity(request.getAuthor()))));
        return response;
    }

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "deleteAuthorRequest")
    @ResponsePayload
    public DeleteAuthorResponse deleteAuthor(@RequestPayload DeleteAuthorRequest request) {
        DeleteAuthorResponse response = new DeleteAuthorResponse();
        libraryService.deleteAuthor(request.getAuthorId());
        response.setMessage("Author deleted successfully");
        return response;
    }

    private Author toSoap(AuthorPersistent entity) {
        Author author = new Author();
        author.setId(entity.getId());
        author.setName(entity.getName());
        author.setSurname(entity.getSurname());
        return author;
    }

    private Book toSoap(BookPersistent entity) {
        Book book = new Book();
        book.setId(entity.getId());
        book.setTitle(entity.getTitle());
        book.setAuthorID(entity.getAuthor().getId());
        return book;
    }

    private AuthorPersistent toEntity(Author author) {
        if (author == null) throw new IllegalArgumentException("Author is required");
        AuthorPersistent entity = new AuthorPersistent();
        entity.setId(author.getId());
        entity.setName(author.getName());
        entity.setSurname(author.getSurname());
        return entity;
    }

    private BookPersistent toEntity(Book book) {
        if (book == null) throw new IllegalArgumentException("Book is required");
        BookPersistent entity = new BookPersistent();
        entity.setId(book.getId());
        entity.setTitle(book.getTitle());
        AuthorPersistent author = new AuthorPersistent();
        author.setId(book.getAuthorID());
        entity.setAuthor(author);
        return entity;
    }
}
