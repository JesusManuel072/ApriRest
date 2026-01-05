package apiRest.controllers;

import jakarta.servlet.http.*;
import jakarta.servlet.*;

import java.io.IOException;

public class SaludoController extends HttpServlet {
	//El navegador hace una petición previa llamada preflight
@Override
protected void doOptions(HttpServletRequest req, HttpServletResponse resp)
        throws ServletException, IOException {

    resp.setHeader("Access-Control-Allow-Origin", "*");
    resp.setHeader("Access-Control-Allow-Methods", "GET, POST, OPTIONS");
    resp.setHeader("Access-Control-Allow-Headers", "Content-Type");
}



    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
 // Habilitar CORS
    resp.setHeader("Access-Control-Allow-Origin", "*");
    resp.setHeader("Access-Control-Allow-Methods", "GET, POST, OPTIONS");
    resp.setHeader("Access-Control-Allow-Headers", "Content-Type");



        resp.setContentType("application/json");
        resp.getWriter().println("{\"mensaje\":\"Hola Jesús, API funcionando\"}");
    }
}

