<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<jsp:include page="/WEB-INF/views/common/navbar.jsp">
    <jsp:param name="pageTitle" value="${isEdit ? 'Edit Category' : 'Create Category'} - SpringBoot4" />
</jsp:include>

<div class="row justify-content-center">
    <div class="col-md-7 col-lg-6">
        <div class="card p-4">
            <div class="d-flex justify-content-between align-items-center mb-3">
                <h3 class="fw-bold mb-0">
                    <c:choose>
                        <c:when test="${isEdit}">Edit Category</c:when>
                        <c:otherwise>Create Category</c:otherwise>
                    </c:choose>
                </h3>
                <a href="${pageContext.request.contextPath}/admin/categories" class="btn btn-sm btn-outline-secondary">
                    &larr; Back
                </a>
            </div>

            <c:if test="${not empty errorMessage}">
                <div class="alert alert-danger py-2"><c:out value="${errorMessage}" /></div>
            </c:if>

            <c:choose>
                <c:when test="${isEdit}">
                    <c:set var="formAction" value="${pageContext.request.contextPath}/admin/categories/edit/${categoryForm.id}" />
                </c:when>
                <c:otherwise>
                    <c:set var="formAction" value="${pageContext.request.contextPath}/admin/categories/create" />
                </c:otherwise>
            </c:choose>

            <form:form action="${formAction}" method="post" modelAttribute="categoryForm">
                <input type="hidden" name="${_csrf.parameterName}" value="${_csrf.token}" />

                <div class="mb-3">
                    <label for="name" class="form-label fw-semibold">Category Name *</label>
                    <form:input path="name" id="name" cssClass="form-control" />
                    <form:errors path="name" cssClass="text-danger small" />
                </div>

                <div class="mb-3">
                    <label for="description" class="form-label fw-semibold">Description</label>
                    <form:textarea path="description" id="description" rows="3" cssClass="form-control" />
                    <form:errors path="description" cssClass="text-danger small" />
                </div>

                <div class="form-check form-switch mb-4">
                    <form:checkbox path="active" id="active" cssClass="form-check-input" />
                    <label for="active" class="form-check-label fw-semibold">Active</label>
                </div>

                <div class="d-flex gap-2">
                    <button type="submit" class="btn btn-primary fw-semibold">
                        <c:choose>
                            <c:when test="${isEdit}">Save Changes</c:when>
                            <c:otherwise>Create Category</c:otherwise>
                        </c:choose>
                    </button>
                    <a href="${pageContext.request.contextPath}/admin/categories" class="btn btn-outline-secondary">Cancel</a>
                </div>
            </form:form>
        </div>
    </div>
</div>

<jsp:include page="/WEB-INF/views/common/footer.jsp" />
