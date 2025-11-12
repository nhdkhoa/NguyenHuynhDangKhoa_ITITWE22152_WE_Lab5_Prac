<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html><head><meta charset="UTF-8">
<title><c:choose><c:when test="${student != null}">Edit Student</c:when><c:otherwise>Add New Student</c:otherwise></c:choose></title>
</head><body>
<h2><c:choose><c:when test="${student != null}">✏️ Edit Student</c:when><c:otherwise>➕ Add New Student</c:otherwise></c:choose></h2>

<form action="student" method="POST">
  <input type="hidden" name="action" value="${student != null ? 'update' : 'insert'}"/>
  <c:if test="${student != null}">
    <input type="hidden" name="id" value="${student.id}"/>
  </c:if>

  <div>
    <label>Student Code:</label><br/>
    <input type="text" name="studentCode" value="${student.studentCode}" ${student != null ? 'readonly' : 'required'}/>
  </div>
  <div>
    <label>Full Name:</label><br/>
    <input type="text" name="fullName" value="${student.fullName}" required/>
  </div>
  <div>
    <label>Email:</label><br/>
    <input type="email" name="email" value="${student.email}"/>
  </div>
  <div>
    <label>Major:</label><br/>
    <input type="text" name="major" value="${student.major}"/>
  </div>
  <br/>
  <button type="submit"><c:choose><c:when test="${student != null}">💾 Update</c:when><c:otherwise>💾 Save</c:otherwise></c:choose></button>
  <a href="student?action=list">Cancel</a>
</form>
</body></html>
