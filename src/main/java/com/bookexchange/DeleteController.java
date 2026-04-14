package com.bookexchange;

import org.springframework.web.bind.annotation.*;
import java.sql.*;

@RestController
public class DeleteController {

    @PostMapping("/deleteBook")
    public String deleteBook(@RequestParam int book_id) {

        try {
            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(
                "DELETE FROM BOOK WHERE book_id=?"
            );

            ps.setInt(1, book_id);
            ps.executeUpdate();

            return "Book Deleted";

        } catch (Exception e) {
            return e.toString();
        }
    }

    @PostMapping("/deleteUser")
    public String deleteUser(@RequestParam int user_id) {

        try {
            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(
                "DELETE FROM USER_TABLE WHERE user_id=?"
            );

            ps.setInt(1, user_id);
            ps.executeUpdate();

            return "User Deleted";

        } catch (Exception e) {
            return e.toString();
        }
    }
}