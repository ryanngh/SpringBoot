<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<jsp:include page="/WEB-INF/views/common/navbar.jsp">
    <jsp:param name="pageTitle" value="Manage Users - SpringBoot4" />
</jsp:include>

<div class="d-flex flex-wrap justify-content-between align-items-center mb-3 gap-2">
    <div>
        <h2 class="fw-bold mb-0">User Management</h2>
        <p class="text-muted small mb-0">Create, search, update, and delete user accounts</p>
    </div>
    <a href="${pageContext.request.contextPath}/admin/users/create" class="btn btn-primary">
        <i class="bi bi-person-plus me-1"></i>New User
    </a>
</div>

<c:if test="${not empty successMessage}">
    <div class="alert alert-success alert-dismissible fade show" role="alert">
        <c:out value="${successMessage}" />
        <button type="button" class="btn-close" data-bs-dismiss="alert"></button>
    </div>
</c:if>
<c:if test="${not empty errorMessage}">
    <div class="alert alert-danger alert-dismissible fade show" role="alert">
        <c:out value="${errorMessage}" />
        <button type="button" class="btn-close" data-bs-dismiss="alert"></button>
    </div>
</c:if>

<div class="card p-3 mb-3">
    <form action="${pageContext.request.contextPath}/admin/users" method="get" class="row g-2 align-items-center">
        <div class="col-md-7">
            <div class="input-group">
                <span class="input-group-text bg-white"><i class="bi bi-search"></i></span>
                <input type="text" name="keyword" value="<c:out value='${keyword}' />"
                       class="form-control" placeholder="Search by username, full name, email, or phone..." />
            </div>
        </div>
        <div class="col-md-2">
            <select name="size" class="form-select" onchange="this.form.submit()">
                <option value="5" ${size == 5 ? 'selected' : ''}>5 / page</option>
                <option value="10" ${size == 10 ? 'selected' : ''}>10 / page</option>
                <option value="20" ${size == 20 ? 'selected' : ''}>20 / page</option>
            </select>
        </div>
        <div class="col-md-3 d-flex gap-2">
            <button type="submit" class="btn btn-dark flex-grow-1">Search</button>
            <a href="${pageContext.request.contextPath}/admin/users" class="btn btn-outline-secondary">Reset</a>
        </div>
    </form>
</div>

<div class="card overflow-hidden">
    <div class="table-responsive">
        <table class="table table-hover align-middle mb-0">
            <thead class="table-light">
            <tr>
                <th style="width: 65px;">ID</th>
                <th>Username</th>
                <th>Full Name</th>
                <th>Email</th>
                <th>Phone</th>
                <th style="width: 95px;">Role</th>
                <th style="width: 100px;">Status</th>
                <th class="text-end" style="width: 170px;">Actions</th>
            </tr>
            </thead>
            <tbody>
            <c:choose>
                <c:when test="${userPage.empty}">
                    <tr>
                        <td colspan="8" class="text-center py-4 text-muted">No users found.</td>
                    </tr>
                </c:when>
                <c:otherwise>
                    <c:forEach var="u" items="${userPage.content}">
                        <tr>
                            <td class="fw-semibold">#<c:out value="${u.id}" /></td>
                            <td class="fw-semibold"><c:out value="${u.username}" /></td>
                            <td><c:out value="${u.fullName}" /></td>
                            <td><c:out value="${u.email}" /></td>
                            <td class="text-muted"><c:out value="${u.phone}" /></td>
                            <td>
                                <c:choose>
                                    <c:when test="${u.role == 'ADMIN'}">
                                        <span class="badge bg-warning text-dark">ADMIN</span>
                                    </c:when>
                                    <c:otherwise>
                                        <span class="badge bg-info-subtle text-info-emphasis border border-info-subtle">USER</span>
                                    </c:otherwise>
                                </c:choose>
                            </td>
                            <td>
                                <c:choose>
                                    <c:when test="${u.enabled}">
                                        <span class="badge bg-success-subtle text-success border border-success-subtle">Enabled</span>
                                    </c:when>
                                    <c:otherwise>
                                        <span class="badge bg-danger-subtle text-danger border border-danger-subtle">Disabled</span>
                                    </c:otherwise>
                                </c:choose>
                            </td>
                            <td class="text-end">
                                <a href="${pageContext.request.contextPath}/admin/users/edit/${u.id}"
                                   class="btn btn-sm btn-outline-primary me-1">
                                    <i class="bi bi-pencil"></i> Edit
                                </a>
                                <form action="${pageContext.request.contextPath}/admin/users/delete/${u.id}"
                                      method="post" class="d-inline"
                                      onsubmit="return confirm('Delete user &quot;${u.username}&quot;?');">
                                    <input type="hidden" name="${_csrf.parameterName}" value="${_csrf.token}" />
                                    <button type="submit" class="btn btn-sm btn-outline-danger">
                                        <i class="bi bi-trash"></i>
                                    </button>
                                </form>
                            </td>
                        </tr>
                    </c:forEach>
                </c:otherwise>
            </c:choose>
            </tbody>
        </table>
    </div>

    <c:if test="${userPage.totalPages > 0}">
        <div class="card-footer bg-white d-flex flex-wrap justify-content-between align-items-center py-3 gap-2">
            <div class="small text-muted">
                Showing page <strong>${userPage.number + 1}</strong> of <strong>${userPage.totalPages}</strong>
                (${userPage.totalElements} total records)
            </div>
            <nav>
                <ul class="pagination pagination-sm mb-0">
                    <c:url var="prevUrl" value="/admin/users">
                        <c:param name="keyword" value="${keyword}" />
                        <c:param name="size" value="${size}" />
                        <c:param name="page" value="${userPage.number - 1}" />
                    </c:url>
                    <li class="page-item ${userPage.first ? 'disabled' : ''}">
                        <a class="page-link" href="${userPage.first ? '#' : prevUrl}">Previous</a>
                    </li>

                    <c:forEach begin="0" end="${userPage.totalPages - 1}" var="i">
                        <c:url var="pageUrl" value="/admin/users">
                            <c:param name="keyword" value="${keyword}" />
                            <c:param name="size" value="${size}" />
                            <c:param name="page" value="${i}" />
                        </c:url>
                        <li class="page-item ${i == userPage.number ? 'active' : ''}">
                            <a class="page-link" href="${pageUrl}">${i + 1}</a>
                        </li>
                    </c:forEach>

                    <c:url var="nextUrl" value="/admin/users">
                        <c:param name="keyword" value="${keyword}" />
                        <c:param name="size" value="${size}" />
                        <c:param name="page" value="${userPage.number + 1}" />
                    </c:url>
                    <li class="page-item ${userPage.last ? 'disabled' : ''}">
                        <a class="page-link" href="${userPage.last ? '#' : nextUrl}">Next</a>
                    </li>
                </ul>
            </nav>
        </div>
    </c:if>
</div>

<jsp:include page="/WEB-INF/views/common/footer.jsp" />
