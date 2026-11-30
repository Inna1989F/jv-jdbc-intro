package mate.academy.lib.dao;

import java.math.BigDecimal;
import java.sql.ResultSet;
import java.sql.SQLException;
import mate.academy.lib.model.Book;

public class BookMapper {
    public Book map(ResultSet resultSet) throws SQLException {
        Book book = new Book();

        book.setId(resultSet.getObject("id", Long.class));
        book.setTitle(resultSet.getObject("title", String.class));
        book.setPrice((resultSet.getObject("price", BigDecimal.class)));

        return book;
    }
}
