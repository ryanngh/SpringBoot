<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<jsp:include page="/WEB-INF/views/common/navbar.jsp">
    <jsp:param name="pageTitle" value="Register - SpringBoot4" />
</jsp:include>

<div class="row justify-content-center">
    <div class="col-md-7 col-lg-6">
        <div class="card p-4">
            <h3 class="fw-bold mb-1 text-center">Create Account</h3>
            <p class="text-muted small text-center mb-4">Register a new user account</p>

            <c:if test="${not empty errorMessage}">
                <div class="alert alert-danger py-2"><c:out value="${errorMessage}" /></div>
            </c:if>

            <form:form action="${pageContext.request.contextPath}/register" method="post" modelAttribute="registerRequest">
                <input type="hidden" name="${_csrf.parameterName}" value="${_csrf.token}" />

                <div class="mb-3">
                    <label for="username" class="form-label fw-semibold">Username *</label>
                    <form:input path="username" id="username" cssClass="form-control" />
                    <form:errors path="username" cssClass="text-danger small" />
                </div>

                <div class="mb-3">
                    <label for="fullName" class="form-label fw-semibold">Full Name *</label>
                    <form:input path="fullName" id="fullName" cssClass="form-control" />
                    <form:errors path="fullName" cssClass="text-danger small" />
                </div>

                <div class="row">
                    <div class="col-md-6 mb-3">
                        <label for="email" class="form-label fw-semibold">Email *</label>
                        <form:input path="email" id="email" type="email" cssClass="form-control" />
                        <form:errors path="email" cssClass="text-danger small" />
                    </div>
                    <div class="col-md-6 mb-3">
                        <label for="phone" class="form-label fw-semibold">Phone</label>
                        <form:input path="phone" id="phone" cssClass="form-control" />
                        <form:errors path="phone" cssClass="text-danger small" />
                    </div>
                </div>

                <div class="row">
                    <div class="col-md-6 mb-3">
                        <label for="password" class="form-label fw-semibold">Password *</label>
                        <form:password path="password" id="password" cssClass="form-control" />
                        <form:errors path="password" cssClass="text-danger small" />
                    </div>
                    <div class="col-md-6 mb-3">
                        <label for="confirmPassword" class="form-label fw-semibold">Confirm Password *</label>
                        <form:password path="confirmPassword" id="confirmPassword" cssClass="form-control" />
                        <form:errors path="confirmPassword" cssClass="text-danger small" />
                    </div>
                </div>

                <button type="submit" class="btn btn-primary w-100 fw-semibold">Register</button>
            </form:form>

            <div class="text-center mt-3 small">
                Already have an account?
                <a href="${pageContext.request.contextPath}/login">Sign in</a>
            </div>
        </div>
    </div>
</div>

<jsp:include page="/WEB-INF/views/common/footer.jsp" />
