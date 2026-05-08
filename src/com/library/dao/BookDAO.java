package com.library.dao;

import com.library.model.Book;
import com.library.util.DatabaseConnection;
import java.sql.*;
import java.util.*;

public class BookDAO {
    private Connection con = DatabaseConnection.getInstance().getConnection();

    public boolean addBook(Book b) {
        try {
            PreparedStatement ps = con.prepareStatement(
                "INSERT INTO books(isbn,title,author,genre,year,quantity,available) VALUES(?,?,?,?,?,?,?)"
            );
            ps.setString(1, b.getIsbn());
            ps.setString(2, b.getTitle());
            ps.setString(3, b.getAuthor());
            ps.setString(4, b.getGenre());
            ps.setInt(5, b.getYear());
            ps.setInt(6, b.getQuantity());
            ps.setInt(7, b.getAvailable());
            return ps.executeUpdate() > 0;
        } catch(Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public List<Book> getAllBooks() {
        List<Book> list = new ArrayList<>();
        try {
            ResultSet rs = con.createStatement().executeQuery("SELECT * FROM books");
            while(rs.next()) {
                Book b = new Book(
                    rs.getString("isbn"),
                    rs.getString("title"),
                    rs.getString("author"),
                    rs.getString("genre"),
                    rs.getInt("year"),
                    rs.getInt("quantity")
                );
                b.setId(rs.getInt("id"));
                b.setAvailable(rs.getInt("available"));
                list.add(b);
            }
        } catch(Exception e) { e.printStackTrace(); }
        return list;
    }
}