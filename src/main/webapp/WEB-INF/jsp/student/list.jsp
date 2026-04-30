<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<html>
<head>
    <title>Students</title>
    <style>
        body { font-family: Arial, sans-serif; background: #f0f2f5; margin: 0; padding: 20px; }
        h1 { color: #333; }
        .container { max-width: 900px; margin: auto; background: white; padding: 30px; border-radius: 10px; box-shadow: 0 2px 10px rgba(0,0,0,0.1); }
        table { width: 100%; border-collapse: collapse; margin-top: 20px; }
        th { background: #4a90e2; color: white; padding: 12px; text-align: left; }
        td { padding: 10px 12px; border-bottom: 1px solid #ddd; }
        tr:hover { background: #f5f5f5; }
        .btn { padding: 8px 14px; border-radius: 5px; text-decoration: none; font-size: 13px; }
        .btn-primary { background: #4a90e2; color: white; }
        .btn-warning { background: #f0ad4e; color: white; }
        .btn-danger  { background: #d9534f; color: white; }
        .btn-success { background: #5cb85c; color: white; }
        .alert-success { background: #dff0d8; color: #3c763d; padding: 10px; border-radius: 5px; margin-bottom: 15px; }
        .alert-error   { background: #f2dede; color: #a94442; padding: 10px; border-radius: 5px; margin-bottom: 15px; }
        .nav { margin-bottom: 20px; }
        .nav a { margin-right: 10px; }
    </style>
</head>
<body>
<div class="container">
    <div class="nav">
        <a href="/students" class="btn btn-primary">Students</a>
        <a href="/courses" class="btn btn-primary">Courses</a>
    </div>
    <h1>Student List</h1>
    <c:if test="${not empty success}">
        <div class="alert-success">${success}</div>
    </c:if>
    <c:if test="${not empty error}">
        <div class="alert-error">${error}</div>
    </c:if>
    <a href="/students/add" class="btn btn-success">+ Add Student</a>
    <table>
        <tr>
            <th>ID</th><th>Name</th><th>Email</th><th>Course</th><th>Actions</th>
        </tr>
        <c:forEach var="s" items="${students}">
            <tr>
                <td>${s.id}</td>
                <td>${s.name}</td>
                <td>${s.email}</td>
                <td>${s.course.courseName}</td>
                <td>
                    <a href="/students/edit/${s.id}" class="btn btn-warning">Edit</a>
                    <a href="/students/delete/${s.id}" class="btn btn-danger"
                       onclick="return confirm('Delete this student?')">Delete</a>
                </td>
            </tr>
        </c:forEach>
    </table>
</div>
</body>
</html>