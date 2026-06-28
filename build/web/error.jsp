<%-- 
NAME: YASMIN SYAMINI BINTI YAHYA
MATRIC NO: 2024876426
ASSIGNMENT: INDIVIDUAL ASSIGNMENT 2
COURSE: CSC584 - ENTERPRISE PROGRAMMING
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <title>Error</title>
        <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css">
    </head>
    <body class="bg-light">
        <div class="container mt-5">
        <div class="alert alert-danger shadow">
            <h2>Error</h2>
            <hr>
            <p>${error}</p>
            <a href="index.html" class="btn btn-primary">
                Back to Home
            </a>
        </div>
        </div>
    </body>
</html>
