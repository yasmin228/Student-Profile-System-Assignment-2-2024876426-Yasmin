<!-- 
NAME: YASMIN SYAMINI BINTI YAHYA
MATRIC NO: 2024876426
ASSIGNMENT: INDIVIDUAL ASSIGNMENT 2
COURSE: CSC584 - ENTERPRISE PROGRAMMING
-->
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
    <title>Profile Information</title>

    <!-- Bootstrap CSS -->
    <link rel="stylesheet"
    href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css">

    <!-- Bootstrap Icons -->
    <link rel="stylesheet"
    href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.3/font/bootstrap-icons.css">

    <meta name="viewport" content="width=device-width, initial-scale=1">
    
    <style>
        body
        {
            background-color:#eef2f7;
            font-family:Arial, sans-serif;
        }

        .card
        {
            max-width:700px;
            margin:40px auto;
            border-radius:10px;
        }

        .header
        {
            background-color:#0d6efd;
            color:white;
            padding:20px;
            text-align:center;
            border-radius:10px 10px 0 0;
        }
    </style>    
    </head>
    
    <body>
        <div class ="container">
            <div class="card shadow">
                <div class="header">
                    <h2>
                        <i class="bi bi-person-vcard"></i>
                        Student Profile
                    </h2>    
                </div>
                <div class="card-body">
                    <!-- Display submitted information -->
                    <p>
                        <strong>Name:</strong>
                        ${profile.name}
                    </p>

                    <p>
                        <strong>Student ID:</strong>
                        ${profile.studentId}
                    </p>

                    <p>
                        <strong>Program:</strong>
                        ${profile.program}
                    </p>

                    <p>
                        <strong>Email:</strong>
                        ${profile.email}
                    </p>

                    <p>
                        <strong>Hobbies:</strong>
                        ${profile.hobbies}
                    </p>

                    <p>
                        <strong>Self Introduction:</strong>
                        ${profile.intro}
                    </p>

                    <div class="mt-4">
                        <a href="index.html" class="btn btn-success">
                            <i class="bi bi-house-fill"></i>
                            Back to Home
                        </a>

                        <a href="ViewProfilesServlet" class="btn btn-primary">
                            <i class="bi bi-card-list"></i>
                            View All Profiles
                        </a>
                    </div>
                </div>
            </div>
        </div>    
    </body>
</html>
