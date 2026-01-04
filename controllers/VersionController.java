package apiRest.controllers;

import jakarta.servlet.http.*;
import jakarta.servlet.*;
import java.io.IOException;

public class VersionController extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        resp.setContentType("application/json");
        resp.getWriter().println("{\"api\":\"apiRest\",\"version\":\"1.0\"}");
    }
}

