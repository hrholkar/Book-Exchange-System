package com.bookexchange;

import org.springframework.web.bind.annotation.*;
import java.sql.*;
import java.util.*;

@RestController
public class ViewBooksController {

    @GetMapping("/viewBooks")
    public List<Map<String, String>> getBooks() {

        List<Map<String, String>> list = new ArrayList<>();

        try {
            // 🔥 Get DB connection
            Connection con = DBConnection.getConnection();
            System.out.println("✅ Connected to DB");

            Statement st = con.createStatement();

            // 🔥 IMPORTANT: use lowercase table name
            ResultSet rs = st.executeQuery("SELECT * FROM public.book");

            while (rs.next()) {
                Map<String, String> row = new HashMap<>();

                row.put("book_id", rs.getString("book_id"));
                row.put("title", rs.getString("title"));
                row.put("author", rs.getString("author"));
                row.put("genre", rs.getString("genre"));

                // Debug print
                System.out.println("📘 Found: " + rs.getString("title"));

                list.add(row);
            }

            // Close connection (good practice)
            rs.close();
            st.close();
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }
}