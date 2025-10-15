import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.*;
import javax.servlet.http.*;

public class ChangePasswordServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
    throws ServletException, IOException {
        String oldpass = request.getParameter("oldpass");
        String newpass = request.getParameter("newpass");
        String confirmpass = request.getParameter("confirmpass");

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        if (!newpass.equals(confirmpass)) {
            out.println("<h3>New password and confirm password must match!</h3>");
        } else {
            out.println("<h3>Password changed successfully!</h3>");
        }
    }
}
