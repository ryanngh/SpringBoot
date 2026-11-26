<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<jsp:include page="/WEB-INF/views/common/navbar.jsp">
    <jsp:param name="pageTitle" value="Access Denied - SpringBoot4" />
</jsp:include>

<div class="row justify-content-center">
    <div class="col-md-6">
        <div class="card p-5 text-center">
            <i class="bi bi-shield-lock text-danger display-3 mb-3"></i>
            <h2 class="fw-bold">403 - Access Denied</h2>
            <p class="text-muted">You do not have permission to access this area. Administrator role is required.</p>
            <div class="mt-3">
                <a href="${pageContext.request.contextPath}/" class="btn btn-primary">Back to Home</a>
            </div>
        </div>
    </div>
</div>

<jsp:include page="/WEB-INF/views/common/footer.jsp" />
