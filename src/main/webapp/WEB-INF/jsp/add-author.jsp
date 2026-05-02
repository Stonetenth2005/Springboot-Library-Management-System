<%@ taglib uri="http://www.springframework.org/tags/form" prefix="form" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <title>Add Author</title>
    <link rel="stylesheet" href="/css/style.css">
</head>
<body>
    <div class="container">
        <h1>Add New Author</h1>
        <c:if test="${not empty error}">
            <div class="error">${error}</div>
        </c:if>
        <form:form action="/add-author" method="POST" modelAttribute="author" class="form">
            <div class="form-group">
                <label>Name:</label>
                <form:input path="name" required="true" />
            </div>
            <div class="form-group">
                <label>Bio:</label>
                <form:textarea path="bio" required="true" />
            </div>
            <div class="form-actions">
                <button type="submit" class="btn btn-primary">Save Author</button>
                <a href="/" class="btn btn-cancel">Cancel</a>
            </div>
        </form:form>
    </div>
</body>
</html>
