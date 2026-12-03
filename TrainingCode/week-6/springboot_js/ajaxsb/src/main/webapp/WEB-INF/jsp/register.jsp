<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Register - BusyCoder Demo</title>
    <style>
        body { font-family: Arial, sans-serif; background:#f4f7fb; margin:0; padding:32px; color:#1f2937; }
        .card { max-width:520px; margin:0 auto; background:white; padding:28px; border-radius:12px; box-shadow:0 8px 28px #00000012; }
        h1 { margin-top:0; } .field { margin:16px 0; }
        label { display:block; margin-bottom:6px; font-weight:600; }
        input, select { width:100%; box-sizing:border-box; padding:11px; border:1px solid #cbd5e1; border-radius:6px; font-size:16px; }
        button { background:#155eef; color:white; border:0; padding:12px 18px; border-radius:6px; cursor:pointer; font-size:16px; }
        .hint { color:#64748b; font-size:13px; } .message { display:block; min-height:18px; margin-top:6px; font-size:14px; }
        .success { color:#15803d; } .error { color:#b91c1c; }
        .alert { background:#fee2e2; color:#991b1b; padding:10px; border-radius:6px; margin-bottom:16px; }
    </style>
</head>
<body>
<div class="card">
    <h1>Create your account</h1>
    <p class="hint">AJAX email availability check — no full-page reload.</p>

    <c:if test="${not empty error}">
        <div class="alert"><c:out value="${error}"/></div>
    </c:if>

    <form action="${pageContext.request.contextPath}/register" method="post">
        <div class="field">
            <label for="fullName">Full name</label>
            <input id="fullName" name="fullName" type="text" maxlength="100"
                   value="<c:out value='${fullName}'/>" required>
        </div>

        <div class="field">
            <label for="email">Email address</label>
            <input id="email" name="email" type="email" maxlength="150"
                   value="<c:out value='${email}'/>" autocomplete="email" required>
            <span id="emailMessage" class="message" aria-live="polite"></span>
        </div>

        <div class="field">
            <label for="city">City</label>
            <select id="city" name="city" required>
                <option value="">Select your city</option>
                <c:forEach var="cityOption" items="${cities}">
                    <option value="${cityOption}" ${city == cityOption ? 'selected' : ''}>
                        <c:out value="${cityOption}"/>
                    </option>
                </c:forEach>
            </select>
        </div>

        <button type="submit">Register</button>
    </form>
    <p class="hint">Try aarav.sharma@example.com to see the “already registered” message.</p>
</div>

<script>
    const emailInput = document.getElementById("email");
    const emailMessage = document.getElementById("emailMessage");
    let requestNumber = 0;

    emailInput.addEventListener("blur", async function () {
        const email = emailInput.value.trim();
        const currentRequest = ++requestNumber;

        emailMessage.textContent = "";
        emailMessage.className = "message";

        if (!email || !emailInput.checkValidity()) {
            return;
        }

        emailMessage.textContent = "Checking email...";
        try {
            const response = await fetch(
                "${pageContext.request.contextPath}/api/check-email?email=" +
                encodeURIComponent(email),
                { headers: { "Accept": "application/json" } }
            );

            if (!response.ok) throw new Error("Request failed");

            const result = await response.json();

            // Ignore an older response if the user has since checked another email.
            if (currentRequest !== requestNumber) return;

            emailMessage.textContent = result.message;
            emailMessage.classList.add(result.available ? "success" : "error");
        } catch (error) {
            if (currentRequest !== requestNumber) return;
            emailMessage.textContent = "Could not check email right now. You can continue and try again.";
            emailMessage.classList.add("error");
        }
    });

    emailInput.addEventListener("input", function () {
        requestNumber++;
        emailMessage.textContent = "";
        emailMessage.className = "message";
    });
</script>
</body>
</html>
