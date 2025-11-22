@WebServlet("/search")
public class EmployeeSearchServlet extends HttpServlet {
    EmployeeDAO dao = new EmployeeDAO();

    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String keyword = req.getParameter("keyword");
        req.setAttribute("list", dao.search(keyword));
        req.getRequestDispatcher("list.jsp").forward(req, resp);
    }
}
