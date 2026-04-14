package com.bookexchange;

import org.springframework.web.bind.annotation.*;
import java.sql.*;

@RestController
public class AddBookController {

    @PostMapping("/addBook")
    public String addBook(@RequestParam int book_id,
                          @RequestParam String title,
                          @RequestParam String author,
                          @RequestParam String genre) {

        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(
                "INSERT INTO BOOK VALUES (?, ?, ?, ?)"
            );

            ps.setInt(1, book_id);
            ps.setString(2, title);
            ps.setString(3, author);
            ps.setString(4, genre);

            ps.executeUpdate();

            return "Book Added Successfully";

        } catch (Exception e) {
            return e.toString();
        }
    }
}