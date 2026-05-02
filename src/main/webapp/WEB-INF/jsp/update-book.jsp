<%@ taglib uri="http://www.springframework.org/tags/form" prefix="form" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <title>Update Book</title>
    <link rel="stylesheet" href="/css/style.css">
</head>
<body>
    <div class="container">
        <h1>Update Book</h1>
        <form:form action="/update-book/${book.id}" method="POST" modelAttribute="book" class="form">
            <div class="form-group">
                <label>Title:</label>
                <form:input path="title" required="true" />
            </div>
            <div class="form-group">
                <label>Genre:</label>
                <form:input path="genre" required="true" />
            </div>
            <div class="form-group">
                <label>ISBN:</label>
                <form:input path="isbn" required="true" />
            </div>
            <div class="form-group">
                <label>Author:</label>
                <form:select path="author.id" required="true">
                    <c:forEach var="author" items="${authors}">
                        <form:option value="${author.id}" label="${author.name}" />
                    </c:forEach>
                </form:select>
            </div>
            <div class="form-actions">
                <button type="submit" class="btn btn-primary">Update Book</button>
                <a href="/" class="btn btn-cancel">Cancel</a>
            </div>
        </form:form>
    </div>
</body>
</html>
