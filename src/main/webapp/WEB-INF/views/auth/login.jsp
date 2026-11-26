<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<jsp:include page="/WEB-INF/views/common/navbar.jsp">
    <jsp:param name="pageTitle" value="Login - SpringBoot4" />
</jsp:include>

<div class="row justify-content-center">
    <div class="col-md-6 col-lg-5">
        <div class="card p-4">
            <h3 class="fw-bold mb-1 text-center">Sign In</h3>
            <p class="text-muted small text-center mb-4">Enter your credentials to continue</p>

            <c:if test="${param.error != null}">
                <div class="alert alert-danger py-2">Invalid username or password, or account is disabled.</div>
            </c:if>
            <c:if test="${param.logout != null}">
                <div class="alert alert-info py-2">You have been logged out successfully.</div>
            </c:if>
            <c:if test="${not empty successMessage}">
                <div class="alert alert-success py-2"><c:out value="${successMessage}" /></div>
            </c:if>

            <form action="${pageContext.request.contextPath}/login" method="post">
                <input type="hidden" name="${_csrf.parameterName}" value="${_csrf.token}" />

                <div class="mb-3">
                    <label for="username" class="form-label fw-semibold">Username</label>
                    <input type="text" id="username" name="username" class="form-control" required autofocus />
                </div>

                <div class="mb-3">
                    <label for="password" class="form-label fw-semibold">Password</label>
                    <input type="password" id="password" name="password" class="form-control" required />
                </div>

                <button type="submit" class="btn btn-primary w-100 fw-semibold">Login</button>
            </form>

            <div class="text-center mt-3 small">
                Don't have an account?
                <a href="${pageContext.request.contextPath}/register">Register here</a>
            </div>

            <hr class="my-3">
            <div class="small text-muted">
                <div class="fw-semibold mb-1">Seeded Accounts:</div>
                <div>Admin: <code>admin</code> / <code>admin123</code></div>
                <div>User: <code>user</code> / <code>user123</code></div>
            </div>
        </div>
    </div>
</div>

<jsp:include page="/WEB-INF/views/common/footer.jsp" />
