<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<jsp:include page="/WEB-INF/views/common/navbar.jsp">
    <jsp:param name="pageTitle" value="Home - SpringBoot4" />
</jsp:include>

<div class="row justify-content-center">
    <div class="col-lg-9">
        <div class="card p-4 p-md-5 mb-4">
            <h1 class="fw-bold mb-2">Spring Boot 4 + JSP/JSTL Management</h1>
            <p class="text-muted mb-4">
                Authentication (Register, Login, Logout) and Role-Based Admin CRUD for Categories and Users with search &amp; pagination.
            </p>

            <c:choose>
                <c:when test="${pageContext.request.userPrincipal != null}">
                    <div class="alert alert-success d-flex align-items-center" role="alert">
                        <i class="bi bi-check-circle-fill me-2"></i>
                        <div>
                            Signed in as <strong><c:out value="${pageContext.request.userPrincipal.name}" /></strong>.
                            <c:if test="${pageContext.request.isUserInRole('ADMIN')}">
                                You have <strong>ADMIN</strong> privileges.
                            </c:if>
                        </div>
                    </div>
                </c:when>
                <c:otherwise>
                    <div class="d-flex flex-wrap gap-2 mb-3">
                        <a href="${pageContext.request.contextPath}/login" class="btn btn-primary">
                            <i class="bi bi-box-arrow-in-right me-1"></i>Login
                        </a>
                        <a href="${pageContext.request.contextPath}/register" class="btn btn-outline-primary">
                            <i class="bi bi-person-plus me-1"></i>Create Account
                        </a>
                    </div>
                </c:otherwise>
            </c:choose>

            <div class="row g-3 mt-2">
                <div class="col-md-6">
                    <div class="card border h-100 p-3">
                        <div class="d-flex justify-content-between align-items-center">
                            <div>
                                <div class="text-muted small">Total Categories</div>
                                <div class="fs-3 fw-bold"><c:out value="${totalCategories}" /></div>
                            </div>
                            <i class="bi bi-tags fs-1 text-primary opacity-50"></i>
                        </div>
                        <c:if test="${pageContext.request.isUserInRole('ADMIN')}">
                            <a href="${pageContext.request.contextPath}/admin/categories" class="btn btn-sm btn-outline-primary mt-3">
                                Manage Categories &rarr;
                            </a>
                        </c:if>
                    </div>
                </div>
                <div class="col-md-6">
                    <div class="card border h-100 p-3">
                        <div class="d-flex justify-content-between align-items-center">
                            <div>
                                <div class="text-muted small">Total Users</div>
                                <div class="fs-3 fw-bold"><c:out value="${totalUsers}" /></div>
                            </div>
                            <i class="bi bi-people fs-1 text-success opacity-50"></i>
                        </div>
                        <c:if test="${pageContext.request.isUserInRole('ADMIN')}">
                            <a href="${pageContext.request.contextPath}/admin/users" class="btn btn-sm btn-outline-success mt-3">
                                Manage Users &rarr;
                            </a>
                        </c:if>
                    </div>
                </div>
            </div>
        </div>
    </div>
</div>

<jsp:include page="/WEB-INF/views/common/footer.jsp" />
