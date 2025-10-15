import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.*;
import javax.servlet.http.*;

public class RegisterServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
    throws ServletException, IOException {
        // Static confirmation (simulated DB storage)
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();
        out.println("<h3>Registration successful! You can now <a href='index.html'>login</a>.</h3>");
    }
}
