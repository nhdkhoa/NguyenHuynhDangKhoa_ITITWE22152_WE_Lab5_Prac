<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html><head>
<meta charset="UTF-8"><title>Student List (MVC)</title>
<style>
body{font-family:Arial;margin:20px} .btn{display:inline-block;padding:8px 14px;background:#007bff;color:#fff;text-decoration:none;border-radius:4px;margin:10px 0}
table{width:100%;border-collapse:collapse} th,td{padding:10px;border-bottom:1px solid #ddd} th{background:#007bff;color:#fff}
.success{background:#d4edda;color:#155724;padding:8px;border:1px solid #c3e6cb;border-radius:4px;margin:10px 0}
</style>
</head><body>
<h1>Student Management (MVC)</h1>

<c:if test="${not empty param.message}">
  <div class="success">${param.message}</div>
</c:if>

<a href="student?action=new" class="btn">➕ Add New Student</a>

<table>
  <thead><tr><th>ID</th><th>Code</th><th>Name</th><th>Email</th><th>Major</th><th>Actions</th></tr></thead>
  <tbody>
    <c:if test="${empty students}">
      <tr><td colspan="6">No students found</td></tr>
    </c:if>
    <c:forEach var="s" items="${students}">
      <tr>
        <td>${s.id}</td>
        <td>${s.studentCode}</td>
        <td>${s.fullName}</td>
        <td>${empty s.email ? 'N/A' : s.email}</td>
        <td>${empty s.major ? 'N/A' : s.major}</td>
        <td>
          <a href="student?action=edit&id=${s.id}">Edit</a> |
          <a href="student?action=delete&id=${s.id}" onclick="return confirm('Delete this student?')">Delete</a>
        </td>
      </tr>
    </c:forEach>
  </tbody>
</table>
</body></html>
