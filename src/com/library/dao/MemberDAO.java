package com.library.dao;

import com.library.model.Member;
import com.library.util.DatabaseConnection;
import java.sql.*;

public class MemberDAO {
    private Connection con = DatabaseConnection.getInstance().getConnection();

    public boolean addMember(Member m) {
        try {
            PreparedStatement ps = con.prepareStatement(
                "INSERT INTO members(name,email,phone) VALUES(?,?,?)"
            );
            ps.setString(1, m.getName());
            ps.setString(2, m.getEmail());
            ps.setString(3, m.getPhone());
            return ps.executeUpdate() > 0;
        } catch(Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}