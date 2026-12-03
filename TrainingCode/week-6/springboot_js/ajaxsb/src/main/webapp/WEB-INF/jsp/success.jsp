<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Registration complete</title>
    <style>
        body { font-family:Arial,sans-serif; background:#f4f7fb; padding:32px; }
        main { max-width:520px; margin:auto; background:white; padding:28px; border-radius:12px; }
        a { color:#155eef; }
    </style>
</head>
<body>
<main>
    <h1>Registration successful</h1>
    <p>Welcome, <strong><c:out value="${registeredName}"/></strong>.</p>
    <p>Email: <c:out value="${registeredEmail}"/></p>
    <a href="${pageContext.request.contextPath}/">Register another user</a>
</main>
</body>
</html>
