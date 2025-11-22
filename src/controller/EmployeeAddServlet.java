@WebServlet("/add")
public class EmployeeAddServlet extends HttpServlet {
    EmployeeDAO dao = new EmployeeDAO();

    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String id = req.getParameter("employee_id");
        String name = req.getParameter("employee_name");
        String dob = req.getParameter("birthday");
        String phone = req.getParameter("phone");
        String email = req.getParameter("email");

        // Validate
        if (id.isEmpty() || name.isEmpty() || email.isEmpty()) {
            req.setAttribute("msg", "All fields required");
            req.getRequestDispatcher("add.jsp").forward(req, resp);
            return;
        }

        dao.insert(new Employee(id, name, dob, phone, email));
        resp.sendRedirect("list");
    }
}
