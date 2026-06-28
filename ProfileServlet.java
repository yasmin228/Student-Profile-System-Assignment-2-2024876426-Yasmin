/**
NAME: YASMIN SYAMINI BINTI YAHYA
MATRIC NO: 2024876426
ASSIGNMENT: INDIVIDUAL ASSIGNMENT 2
COURSE: CSC584 - ENTERPRISE PROGRAMMING
*/
package com.profile.controller;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import com.profile.bean.ProfileBean;
import com.profile.util.DBConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;

public class ProfileServlet extends HttpServlet {
    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        // Retrieve data from HTML form
        String name = request.getParameter("name");
        String studentId = request.getParameter("studentId");
        String program = request.getParameter("program");
        String email = request.getParameter("email");
        String hobbies = request.getParameter("hobbies");
        String intro = request.getParameter("intro");

        // Simple server-side validation
        if (name == null || name.trim().isEmpty() || studentId == null || studentId.trim().isEmpty()) {
            request.setAttribute("error", "Name and Student ID are required.");
            request.getRequestDispatcher("error.jsp").forward(request, response);
            return;
        }
        
        // Create JavaBean object
        ProfileBean profile = new ProfileBean();

        profile.setName(name);
        profile.setStudentId(studentId);
        profile.setProgram(program);
        profile.setEmail(email);
        profile.setHobbies(hobbies);
        profile.setIntro(intro);

        try {
            //Connect to database
            Connection conn = DBConnection.getConnection();
            //SQL Insert statement
            String sql = "INSERT INTO profiles (name, studentId, program, email, hobbies, intro) VALUES (?, ?, ?, ?, ?, ?)";
            // Prepare SQL statement
            PreparedStatement ps = conn.prepareStatement(sql);
            //Set values
            ps.setString(1, profile.getName());
            ps.setString(2, profile.getStudentId());
            ps.setString(3, profile.getProgram());
            ps.setString(4, profile.getEmail());
            ps.setString(5, profile.getHobbies());
            ps.setString(6, profile.getIntro());
            //Execute SQL
            ps.executeUpdate();
            //Close resources
            ps.close();
            conn.close();
            // Redirect to View Profiles page
            response.sendRedirect("ViewProfilesServlet");
        } catch (Exception e) {

            e.printStackTrace();

            request.setAttribute("error",
                    "Unable to save profile into database.");

            request.getRequestDispatcher("error.jsp")
                    .forward(request, response);
        }
    }

    /**
     * Handles the HTTP GET method.
     */
    @Override
    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        // Redirect user back to the form page
        response.sendRedirect("index.html");
    }

    /**
     * Handles the HTTP POST method.
     */
    @Override
    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        processRequest(request, response);
    }

    /**
     * Returns a short description of the servlet.
     */
    @Override
    public String getServletInfo() {
        return "Student Profile Servlet";
    }
}