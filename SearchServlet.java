/**
NAME: YASMIN SYAMINI BINTI YAHYA
MATRIC NO: 2024876426
ASSIGNMENT: INDIVIDUAL ASSIGNMENT 2
COURSE: CSC584 - ENTERPRISE PROGRAMMING
 */
package com.profile.controller;

import com.profile.bean.ProfileBean;
import com.profile.util.DBConnection;
import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class SearchServlet extends HttpServlet {
    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // Get the keyword entered by the user
        String keyword = request.getParameter("keyword");
        ArrayList<ProfileBean> profiles = new ArrayList<>();

        try {
            //Connect to database
            Connection conn = DBConnection.getConnection();
            //Search multiple fields
            String sql =  "SELECT * FROM profiles WHERE " + "name LIKE ? OR " + "studentId LIKE ? OR " + "program LIKE ? OR " + "email LIKE ? OR " + "hobbies LIKE ? OR " + "intro LIKE ?";
            
            PreparedStatement ps = conn.prepareStatement(sql);
            String search = "%" + keyword + "%";

            ps.setString(1, search);
            ps.setString(2, search);
            ps.setString(3, search);
            ps.setString(4, search);
            ps.setString(5, search);
            ps.setString(6, search);
            ResultSet rs = ps.executeQuery();
            
            //Store matching records
            while(rs.next()){
                ProfileBean profile = new ProfileBean();
                profile.setId(rs.getInt("id"));
                profile.setName(rs.getString("name"));
                profile.setStudentId(rs.getString("studentId"));
                profile.setProgram(rs.getString("program"));
                profile.setEmail(rs.getString("email"));
                profile.setHobbies(rs.getString("hobbies"));
                profile.setIntro(rs.getString("intro"));
                profiles.add(profile);
            }
            rs.close();
            ps.close();
            conn.close();
        }
        catch(Exception e){
            e.printStackTrace();
            request.setAttribute("error", "Unable to search student profile.");
            request.getRequestDispatcher("error.jsp").forward(request, response);
            return;
        }
        //Send search results to JSP
        request.setAttribute("profiles", profiles);
        request.getRequestDispatcher("viewProfiles.jsp").forward(request,response);
    }
 
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    @Override
    public String getServletInfo() {
        return "Search Student Profiles";
    }
}
