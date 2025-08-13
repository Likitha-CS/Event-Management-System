package com.example.servlet;

import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;
import java.sql.*;
import javax.servlet.annotation.WebServlet;

@WebServlet("/EventServlet")
public class EventServlet extends HttpServlet {
    private static final String DB_URL = "jdbc:mysql://localhost:3306/eventdb";
    private static final String DB_USER = "root";
    private static final String DB_PASS = "cslikitha";

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String action = request.getParameter("action");
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(DB_URL, DB_USER, DB_PASS);

            if ("addEvent".equals(action)) {
                String name = request.getParameter("eventName");
                String date = request.getParameter("eventDate");
                String location = request.getParameter("eventLocation");

                String sql = "INSERT INTO events (name, date, location) VALUES (?, ?, ?)";
                PreparedStatement ps = con.prepareStatement(sql);
                ps.setString(1, name);
                ps.setString(2, date);
                ps.setString(3, location);
                ps.executeUpdate();

                out.println("<h2>Event added successfully!</h2>");
                out.println("<a href='index.html'>Back</a>");

            } else if ("register".equals(action)) {
                int eventId = Integer.parseInt(request.getParameter("eventId"));
                String userName = request.getParameter("userName");
                String email = request.getParameter("email");

                String sql = "INSERT INTO registrations (event_id, user_name, email) VALUES (?, ?, ?)";
                PreparedStatement ps = con.prepareStatement(sql);
                ps.setInt(1, eventId);
                ps.setString(2, userName);
                ps.setString(3, email);
                ps.executeUpdate();

                out.println("<h2>Registered successfully!</h2>");
                out.println("<a href='index.html'>Back</a>");
            }

            con.close();
        } catch (Exception e) {
            e.printStackTrace(out);
        }
       
    }
}
