<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<html>
<head>
    <title>Edit Course</title>
    <style>
        body { font-family: Arial, sans-serif; background: #f0f2f5; margin: 0; padding: 20px; }
        .container { max-width: 500px; margin: auto; background: white; padding: 30px; border-radius: 10px; box-shadow: 0 2px 10px rgba(0,0,0,0.1); }
        h1 { color: #333; }
        label { display: block; margin-bottom: 5px; font-weight: bold; color: #555; }
        input { width: 100%; padding: 10px; margin-bottom: 15px; border: 1px solid #ddd; border-radius: 5px; box-sizing: border-box; font-size: 14px; }
        button { background: #f0ad4e; color: white; padding: 10px 20px; border: none; border-radius: 5px; cursor: pointer; font-size: 15px; }
        .back { display: inline-block; margin-top: 10px; color: #4a90e2; text-decoration: none; }
    </style>
</head>
<body>
<div class="container">
    <h1>Edit Course</h1>
    <form action="/courses/edit/${course.id}" method="post">
        <label>Course Name:</label>
        <input type="text" name="courseName" value="${course.courseName}" required />
        <label>Duration:</label>
        <input type="text" name="duration" value="${course.duration}" required />
        <label>Description:</label>
        <input type="text" name="description" value="${course.description}" required />
        <button type="submit">Update Course</button>
    </form>
    <a href="/courses" class="back">← Back to List</a>
</div>
</body>
</html>