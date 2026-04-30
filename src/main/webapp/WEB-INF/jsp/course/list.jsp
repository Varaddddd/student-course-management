<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<html>
<head>
    <title>Courses</title>
    <style>
        body { font-family: Arial, sans-serif; background: #f0f2f5; margin: 0; padding: 20px; }
        .container { max-width: 900px; margin: auto; background: white; padding: 30px; border-radius: 10px; box-shadow: 0 2px 10px rgba(0,0,0,0.1); }
        h1 { color: #333; }
        table { width: 100%; border-collapse: collapse; margin-top: 20px; }
        th { background: #5cb85c; color: white; padding: 12px; text-align: left; }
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
    <h1>Course List</h1>
    <c:if test="${not empty success}"><div class="alert-success">${success}</div></c:if>
    <c:if test="${not empty error}"><div class="alert-error">${error}</div></c:if>
    <a href="/courses/add" class="btn btn-success">+ Add Course</a>
    <table>
        <tr>
            <th>ID</th><th>Course Name</th><th>Duration</th><th>Description</th><th>Actions</th>
        </tr>
        <c:forEach var="c" items="${courses}">
            <tr>
                <td>${c.id}</td>
                <td>${c.courseName}</td>
                <td>${c.duration}</td>
                <td>${c.description}</td>
                <td>
                    <a href="/courses/edit/${c.id}" class="btn btn-warning">Edit</a>
                    <a href="/courses/delete/${c.id}" class="btn btn-danger"
                       onclick="return confirm('Delete this course?')">Delete</a>
                </td>
            </tr>
        </c:forEach>
    </table>
</div>
</body>
</html>