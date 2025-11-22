@WebServlet("/edit")
public class EmployeeEditServlet extends HttpServlet {
    EmployeeDAO dao = new EmployeeDAO();

    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        req.setAttribute("emp", dao.getById(req.getParameter("id")));
        req.getRequestDispatcher("edit.jsp").forward(req, resp);
    }

    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        dao.update(new Employee(
                req.getParameter("employee_id"),
                req.getParameter("employee_name"),
                req.getParameter("birthday"),
                req.getParameter("phone"),
                req.getParameter("email")
        ));
        resp.sendRedirect("list");
    }
}
