<%@ taglib uri="http://www.springframework.org/tags/form" prefix="form" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <title>Update Author</title>
    <link rel="stylesheet" href="/css/style.css">
</head>
<body>
    <div class="container">
        <h1>Update Author</h1>
        <form:form action="/update-author/${author.id}" method="POST" modelAttribute="author" class="form">
            <div class="form-group">
                <label>Name:</label>
                <form:input path="name" required="true" />
            </div>
            <div class="form-group">
                <label>Bio:</label>
                <form:textarea path="bio" required="true" />
            </div>
            <div class="form-actions">
                <button type="submit" class="btn btn-primary">Update Author</button>
                <a href="/" class="btn btn-cancel">Cancel</a>
            </div>
        </form:form>
    </div>
</body>
</html>
