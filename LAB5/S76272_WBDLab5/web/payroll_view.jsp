<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <title>Employee Payroll</title>
</head>
<body>
    <h2>Employee Payroll System</h2>
    <table border="1" cellpadding="8">
        <tr style="background-color: #f2f2f2;">
            <th>Emp ID</th>
            <th>Name</th>
            <th>Department</th>
            <th>Basic Salary (RM)</th>
            <th>Status</th>
        </tr>
        
        <c:forEach var="emp" items="${employeeList}">
            <tr>
                <td>${emp.empId}</td>
                <td>${emp.name}</td>
                <td>${emp.department}</td>
                <td>${emp.basicSalary}</td>
                
                <td>
                    <c:choose>
                        <c:when test="${emp.basicSalary >= 3000}">
                            <span style="color: green; font-weight: bold;">Senior</span>
                        </c:when>
                        <c:otherwise>
                            <span style="color: orange; font-weight: bold;">Junior</span>
                        </c:otherwise>
                    </c:choose>
                </td>
            </tr>
        </c:forEach>
    </table>
</body>
</html>