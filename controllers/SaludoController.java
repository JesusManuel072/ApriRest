package apiRest.controllers;

import jakarta.servlet.http.*;
import jakarta.servlet.*;

import java.io.IOException;

public class SaludoController extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        resp.setContentType("application/json");
        resp.getWriter().println("{\"mensaje\":\"Hola Jesús, API funcionando\"}");
    }
}

