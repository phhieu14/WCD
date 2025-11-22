<%@ page contentType="text/html;charset=UTF-8" %>
<html>
<head>
    <title>Add Employee</title>
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css">
</head>

<body class="p-4 bg-light">

<div class="container col-md-6">
    <h3 class="mb-3">Add New Employee</h3>

    <form action="add" method="post" class="card p-3">

        <label>Employee ID:</label>
        <input type="text" name="employee_id" class="form-control" required>

        <label class="mt-2">Employee Name:</label>
        <input type="text" name="employee_name" class="form-control" required>

        <label class="mt-2">Birthday:</label>
        <input type="date" name="birthday" class="form-control" required>

        <label class="mt-2">Phone:</label>
        <input type="text" name="phone" class="form-control" required>

        <label class="mt-2">Email:</label>
        <input type="email" name="email" class="form-control" required>

        <button class="btn btn-primary mt-3">Save</button>
        <a href="list" class="btn btn-secondary mt-3">Back</a>
    </form>
</div>

</body>
</html>
