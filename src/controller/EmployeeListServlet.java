@WebServlet("/list")
public class EmployeeListServlet extends HttpServlet {
    private EmployeeDAO dao = new EmployeeDAO();

    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        req.setAttribute("list", dao.getAll());
        req.getRequestDispatcher("list.jsp").forward(req, resp);
    }
}
