<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<jsp:include page="/WEB-INF/views/common/navbar.jsp">
    <jsp:param name="pageTitle" value="${isEdit ? 'Edit User' : 'Create User'} - SpringBoot4" />
</jsp:include>

<div class="row justify-content-center">
    <div class="col-md-8 col-lg-7">
        <div class="card p-4">
            <div class="d-flex justify-content-between align-items-center mb-3">
                <h3 class="fw-bold mb-0">
                    <c:choose>
                        <c:when test="${isEdit}">Edit User</c:when>
                        <c:otherwise>Create User</c:otherwise>
                    </c:choose>
                </h3>
                <a href="${pageContext.request.contextPath}/admin/users" class="btn btn-sm btn-outline-secondary">
                    &larr; Back
                </a>
            </div>

            <c:if test="${not empty errorMessage}">
                <div class="alert alert-danger py-2"><c:out value="${errorMessage}" /></div>
            </c:if>

            <c:choose>
                <c:when test="${isEdit}">
                    <c:set var="formAction" value="${pageContext.request.contextPath}/admin/users/edit/${userForm.id}" />
                </c:when>
                <c:otherwise>
                    <c:set var="formAction" value="${pageContext.request.contextPath}/admin/users/create" />
                </c:otherwise>
            </c:choose>

            <form:form action="${formAction}" method="post" modelAttribute="userForm">
                <input type="hidden" name="${_csrf.parameterName}" value="${_csrf.token}" />

                <div class="row">
                    <div class="col-md-6 mb-3">
                        <label for="username" class="form-label fw-semibold">Username *</label>
                        <form:input path="username" id="username" cssClass="form-control" />
                        <form:errors path="username" cssClass="text-danger small" />
                    </div>
                    <div class="col-md-6 mb-3">
                        <label for="fullName" class="form-label fw-semibold">Full Name *</label>
                        <form:input path="fullName" id="fullName" cssClass="form-control" />
                        <form:errors path="fullName" cssClass="text-danger small" />
                    </div>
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
                        <label for="password" class="form-label fw-semibold">
                            Password <c:if test="${!isEdit}">*</c:if>
                        </label>
                        <form:password path="password" id="password" cssClass="form-control"
                                       placeholder="${isEdit ? 'Leave blank to keep current password' : 'Minimum 6 characters'}" />
                        <form:errors path="password" cssClass="text-danger small" />
                    </div>
                    <div class="col-md-6 mb-3">
                        <label for="role" class="form-label fw-semibold">Role *</label>
                        <form:select path="role" id="role" cssClass="form-select">
                            <form:options items="${roles}" />
                        </form:select>
                        <form:errors path="role" cssClass="text-danger small" />
                    </div>
                </div>

                <div class="form-check form-switch mb-4">
                    <form:checkbox path="enabled" id="enabled" cssClass="form-check-input" />
                    <label for="enabled" class="form-check-label fw-semibold">Account Enabled</label>
                </div>

                <div class="d-flex gap-2">
                    <button type="submit" class="btn btn-primary fw-semibold">
                        <c:choose>
                            <c:when test="${isEdit}">Save Changes</c:when>
                            <c:otherwise>Create User</c:otherwise>
                        </c:choose>
                    </button>
                    <a href="${pageContext.request.contextPath}/admin/users" class="btn btn-outline-secondary">Cancel</a>
                </div>
            </form:form>
        </div>
    </div>
</div>

<jsp:include page="/WEB-INF/views/common/footer.jsp" />
