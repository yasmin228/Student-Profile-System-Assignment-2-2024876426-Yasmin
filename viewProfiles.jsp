<%-- 
NAME: YASMIN SYAMINI BINTI YAHYA
MATRIC NO: 2024876426
ASSIGNMENT: INDIVIDUAL ASSIGNMENT 2
COURSE: CSC584 - ENTERPRISE PROGRAMMING
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="java.util.ArrayList"%>
<%@page import="com.profile.bean.ProfileBean"%>
<!DOCTYPE html>
<html>
    <head>
        <title>All Student Profiles</title>
        <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css">
    </head>
    <body class="bg-light">
    <div class="container mt-4">
        <div class="card shadow">
            <div class="card-header bg-primary text-white">
                <h2><i class="bi bi-card-list"></i>
                    All Student Profiles
                </h2>
            </div>
            <div class="card-body">
                <%ArrayList<ProfileBean> profiles = (ArrayList<ProfileBean>)request.getAttribute("profiles");%>
                <h5>
                    Total Students :
                    <%= profiles == null ? 0 : profiles.size() %>
                </h5>
                <table class="table table-bordered table-hover table-striped">
                    <tr class="table-primary">
                        <th>ID</th>
                        <th>Name</th>
                        <th>Student ID</th>
                        <th>Program</th>
                        <th>Email</th>
                        <th>Hobbies</th>
                        <th>Introduction</th>
                    </tr>
                    <%if(profiles != null && !profiles.isEmpty()){ 
                        for(ProfileBean p : profiles){
                    %>
                    <tr>
                        <td><%= p.getId()%></td>
                        <td><%= p.getName()%></td>
                        <td><%= p.getStudentId()%></td>
                        <td><%= p.getProgram()%></td>
                        <td><%= p.getEmail()%></td>
                        <td><%= p.getHobbies()%></td>
                        <td><%= p.getIntro()%></td>
                    </tr>

                    <%
                    }

                    }else{
                    %>
                    <tr>
                        <td colspan="7" class="text-center text-danger">
                            No student profile found.
                        </td>
                    </tr>   
                    <%

                    }

                    %>
                </table>
                <a href="index.html" class="btn btn-primary">
                    <i class="bi bi-house-fill"></i>
                    Back Home
                </a>
            </div>
        </div>
    </div>
    </body>
</html>
