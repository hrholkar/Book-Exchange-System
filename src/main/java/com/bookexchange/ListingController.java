package com.bookexchange;

import org.springframework.web.bind.annotation.*;
import java.sql.*;

@RestController
public class ListingController {

    @PostMapping("/addListing")
    public String addListing(@RequestParam int listing_id,
                             @RequestParam int user_id,
                             @RequestParam int book_id,
                             @RequestParam double price,
                             @RequestParam String availability) {

        try {
            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(
                "INSERT INTO LISTING VALUES (?, ?, ?, ?, ?)"
            );

            ps.setInt(1, listing_id);
            ps.setInt(2, user_id);
            ps.setInt(3, book_id);
            ps.setDouble(4, price);
            ps.setString(5, availability);

            ps.executeUpdate();

            return "Listing Created Successfully";

        } catch (Exception e) {
            return e.toString();
        }
    }
}