<%@ page import="model.Employee" %>
<%@ page contentType="text/html;charset=UTF-8" %>

<%
    Employee e = (Employee) request.getAttribute("emp");
%>

<html>
<head>
    <title>Edit Employee</title>
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css">
</head>

<body class="p-4 bg-light">

<div class="container col-md-6">
    <h3 class="mb-3">Edit Employee</h3>

    <form action="edit" method="post" class="card p-3">

        <label>Employee ID:</label>
        <input type="text" name="employee_id" readonly value="<%= e.getEmployeeId() %>"
               class="form-control">

        <label class="mt-2">Employee Name:</label>
        <input type="text" name="employee_name" value="<%= e.getEmployeeName() %>"
               class="form-control" required>

        <label class="mt-2">Birthday:</label>
        <input type="date" name="birthday" value="<%= e.getBirthday() %>"
               class="form-control" required>

        <label class="mt-2">Phone:</label>
        <input type="text" name="phone" value="<%= e.getPhoneNumber() %>"
               class="form-control" required>

        <label class="mt-2">Email:</label>
        <input type="email" name="email" value="<%= e.getEmail() %>"
               class="form-control" required>

        <button class="btn btn-success mt-3">Update</button>
        <a href="list" class="btn btn-secondary mt-3">Back</a>
    </form>
</div>

</body>
</html>
