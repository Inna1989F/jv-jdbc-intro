package mate.academy;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;
import mate.academy.lib.dao.BookDao;
import mate.academy.lib.injection.Injector;
import mate.academy.lib.model.Book;

public class Main {

    public static void main(String[] args) {
        Injector injector = Injector.getInstance("mate.academy.lib");
        BookDao bookDao;
        bookDao = (BookDao) injector.getInstance(BookDao.class);

        System.out.println("DAO created successfully!");

        Book book = new Book();
        book.setTitle("The Hobbit");
        book.setPrice(new BigDecimal("19.99"));
        Book savedBook = bookDao.create(book);
        System.out.println("Created: " + savedBook);

        Optional<Book> foundBook = bookDao.findById(savedBook.getId());
        System.out.println("Found: " + foundBook);

        List<Book> books = bookDao.findAll();
        System.out.println("All books: " + books);

        savedBook.setTitle("The Hobbit: Updated Edition");
        savedBook.setPrice(new BigDecimal("24.99"));

        Book updatedBook = bookDao.update(savedBook);
        System.out.println("Updated: " + updatedBook);

        boolean deleted = bookDao.deleteById(savedBook.getId());
        System.out.println("Deleted: " + deleted);

        System.out.println(
                    "After delete: " + bookDao.findById(savedBook.getId()));
    }
}




