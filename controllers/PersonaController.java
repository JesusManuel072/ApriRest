package apiRest.controllers;

import jakarta.servlet.http.*;
import jakarta.servlet.*;
import java.io.*;

public class PersonaController extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        // Leer JSON
        String body = req.getReader().lines().reduce("", (a, b) -> a + b);

        // Validación básica
        if (body == null || body.isEmpty()) {
            resp.setContentType("application/json");
            resp.getWriter().println("{\"error\":\"JSON vacío\"}");
            return;
        }

        resp.setContentType("application/json");
        resp.getWriter().println("{\"status\":\"ok\",\"recibido\":" + body + "}");
    }
}

