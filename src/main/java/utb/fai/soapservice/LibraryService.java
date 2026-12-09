package utb.fai.soapservice;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import utb.fai.soapservice.Model.AuthorPersistent;
import utb.fai.soapservice.Model.BookPersistent;
import utb.fai.soapservice.Repository.AuthorRepository;
import utb.fai.soapservice.Repository.BookRepository;

@Service
@Transactional
public class LibraryService {
    private final BookRepository bookRepository;
    private final AuthorRepository authorRepository;

    public LibraryService(BookRepository bookRepository, AuthorRepository authorRepository) {
        this.bookRepository = bookRepository;
        this.authorRepository = authorRepository;
    }

    @Transactional(readOnly = true)
    public AuthorPersistent getAuthor(long authorId) {
        return authorRepository.findById(authorId)
            .orElseThrow(() -> new IllegalArgumentException("Author not found: " + authorId));
    }

    @Transactional(readOnly = true)
    public BookPersistent getBook(long bookId) {
        return bookRepository.findById(bookId)
            .orElseThrow(() -> new IllegalArgumentException("Book not found: " + bookId));
    }

    public AuthorPersistent createAuthor(AuthorPersistent author) {
    validateWord(author.getName(), "Name");
    validateWord(author.getSurname(), "Surname");

    author.setId(null);

    return authorRepository.save(author);
    }

    public BookPersistent createBook(BookPersistent book) {
    validateTitle(book.getTitle());

    book.setId(null);
    book.setAuthor(getAuthor(book.getAuthor().getId()));

    return bookRepository.save(book);
    }

    public BookPersistent updateBook(long bookId, BookPersistent book) {
        validateTitle(book.getTitle());
        BookPersistent existing = getBook(bookId);
        AuthorPersistent author = getAuthor(book.getAuthor().getId());
        existing.setTitle(book.getTitle());
        existing.setAuthor(author);
        return bookRepository.save(existing);
    }

    public void deleteBook(long bookId) {
        bookRepository.delete(getBook(bookId));
    }

    public void deleteAuthor(long authorId) {
        AuthorPersistent author = getAuthor(authorId);
        bookRepository.deleteByAuthor_Id(authorId);
        bookRepository.flush();
        authorRepository.delete(author);
    }

    private void validateWord(String value, String field) {
        if (value == null || value.isBlank() || value.codePoints().anyMatch(c ->
                Character.isWhitespace(c) || Character.isSpaceChar(c))) {
            throw new IllegalArgumentException(field + " must contain exactly one word");
        }
    }

    private void validateTitle(String title) {
        if (title == null || title.isBlank()) {
            throw new IllegalArgumentException("Title must not be empty");
        }
    }
}
