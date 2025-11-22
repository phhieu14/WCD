<%@ page import="java.util.*, model.Employee" %>
<%@ page contentType="text/html;charset=UTF-8" %>
<html>
<head>
    <title>Employee List</title>
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css">
</head>
<body class="p-4 bg-light">

<div class="container">
    <h2 class="mb-4 text-center">ABC Company's Employee List</h2>

    <!-- Add New + Search -->
    <div class="d-flex justify-content-between mb-3">
        <a href="add.jsp" class="btn btn-primary">Add New</a>

        <form action="search" method="post" class="d-flex">
            <input type="text" name="keyword" class="form-control" placeholder="Search...">
            <button class="btn btn-secondary ms-2">Search</button>
        </form>
    </div>

    <!-- Table -->
    <table class="table table-bordered table-hover bg-white">
        <thead class="table-dark">
        <tr>
            <th>No</th>
            <th>Employee Id</th>
            <th>Employee Name</th>
            <th>Birthday</th>
            <th>Phone</th>
            <th>Email</th>
            <th style="width:120px;">Action</th>
        </tr>
        </thead>

        <tbody>
        <%
            List<Employee> list = (List<Employee>) request.getAttribute("list");
            int index = 1;
            for (Employee e : list) {
        %>
            <tr>
                <td><%= index++ %></td>
                <td><%= e.getEmployeeId() %></td>
                <td><%= e.getEmployeeName() %></td>
                <td><%= e.getBirthday() %></td>
                <td><%= e.getPhoneNumber() %></td>
                <td><%= e.getEmail() %></td>
                <td>
                    <a href="edit?id=<%= e.getEmployeeId() %>" class="btn btn-warning btn-sm">Edit</a>
                    <a href="delete?id=<%= e.getEmployeeId() %>" class="btn btn-danger btn-sm"
                       onclick="return confirm('Delete this employee?')">Delete</a>
                </td>
            </tr>
        <% } %>
        </tbody>
    </table>
</div>

</body>
</html>
