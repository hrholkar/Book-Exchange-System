package com.bookexchange;

import org.springframework.web.bind.annotation.*;
import java.sql.*;

@RestController
public class UpdateController {

    @PostMapping("/updateBook")
    public String updateBook(@RequestParam int book_id,
                             @RequestParam(required = false) String title,
                             @RequestParam(required = false) String author,
                             @RequestParam(required = false) String genre) {

        try {
            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(
                "UPDATE BOOK SET title=?, author=?, genre=? WHERE book_id=?"
            );

            ps.setString(1, title);
            ps.setString(2, author);
            ps.setString(3, genre);
            ps.setInt(4, book_id);

            ps.executeUpdate();

            return "Book Updated";

        } catch (Exception e) {
            return e.toString();
        }
    }

    @PostMapping("/updateUser")
    public String updateUser(@RequestParam int user_id,
                             @RequestParam(required = false) String name,
                             @RequestParam(required = false) String email,
                             @RequestParam(required = false) String phone) {

        try {
            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(
                "UPDATE USER_TABLE SET name=?, email=?, phone=? WHERE user_id=?"
            );

            ps.setString(1, name);
            ps.setString(2, email);
            ps.setString(3, phone);
            ps.setInt(4, user_id);

            ps.executeUpdate();

            return "User Updated";

        } catch (Exception e) {
            return e.toString();
        }
    }
}