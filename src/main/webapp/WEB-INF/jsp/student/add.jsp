<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<html>
<head>
    <title>Add Student</title>
    <style>
        body { font-family: Arial, sans-serif; background: #f0f2f5; margin: 0; padding: 20px; }
        .container { max-width: 500px; margin: auto; background: white; padding: 30px; border-radius: 10px; box-shadow: 0 2px 10px rgba(0,0,0,0.1); }
        h1 { color: #333; margin-bottom: 20px; }
        label { display: block; margin-bottom: 5px; font-weight: bold; color: #555; }
        input, select { width: 100%; padding: 10px; margin-bottom: 15px; border: 1px solid #ddd; border-radius: 5px; box-sizing: border-box; font-size: 14px; }
        button { background: #4a90e2; color: white; padding: 10px 20px; border: none; border-radius: 5px; cursor: pointer; font-size: 15px; }
        button:hover { background: #357abd; }
        .back { display: inline-block; margin-top: 10px; color: #4a90e2; text-decoration: none; }
        .alert-error { background: #f2dede; color: #a94442; padding: 10px; border-radius: 5px; margin-bottom: 15px; }
    </style>
</head>
<body>
<div class="container">
    <h1>Add New Student</h1>
    <c:if test="${not empty error}">
        <div class="alert-error">${error}</div>
    </c:if>
    <form action="/students/add" method="post">
        <label>Name:</label>
        <input type="text" name="name" required />
        <label>Email:</label>
        <input type="email" name="email" required />
        <label>Course:</label>
        <select name="courseId" required>
            <option value="">-- Select Course --</option>
            <c:forEach var="c" items="${courses}">
                <option value="${c.id}">${c.courseName}</option>
            </c:forEach>
        </select>
        <button type="submit">Save Student</button>
    </form>
    <a href="/students" class="back">← Back to List</a>
</div>
</body>
</html>