package com.library.dao;

import com.library.util.DatabaseConnection;
import java.sql.*;

public class TransactionDAO {
    private Connection con = DatabaseConnection.getInstance().getConnection();

    public boolean issueBook(int bookId, int memberId) {
        try {
            PreparedStatement ps = con.prepareStatement(
                "INSERT INTO transactions(book_id,member_id,issue_date) VALUES(?,?,NOW())"
            );
            ps.setInt(1, bookId);
            ps.setInt(2, memberId);
            return ps.executeUpdate() > 0;
        } catch(Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}