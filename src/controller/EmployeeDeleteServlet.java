@WebServlet("/delete")
public class EmployeeDeleteServlet extends HttpServlet {
    EmployeeDAO dao = new EmployeeDAO();

    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        dao.delete(req.getParameter("id"));
        resp.sendRedirect("list");
    }
}
