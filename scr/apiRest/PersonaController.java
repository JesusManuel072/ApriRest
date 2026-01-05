package apiRest.controllers;

import jakarta.servlet.http.*;
import jakarta.servlet.*;
import java.io.*;

public class PersonaController extends HttpServlet {
	//El navegador hace una petición previa llamada preflight
@Override
protected void doOptions(HttpServletRequest req, HttpServletResponse resp)
        throws ServletException, IOException {

    resp.setHeader("Access-Control-Allow-Origin", "*");
    resp.setHeader("Access-Control-Allow-Methods", "GET, POST, OPTIONS");
    resp.setHeader("Access-Control-Allow-Headers", "Content-Type");
}


	//este metodo se añade para que al entrar por url no de error ya que es un metodo GET el entrar por url
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp)
        throws ServletException, IOException {
 // Habilitar CORS
    resp.setHeader("Access-Control-Allow-Origin", "*");
    resp.setHeader("Access-Control-Allow-Methods", "GET, POST, OPTIONS");
    resp.setHeader("Access-Control-Allow-Headers", "Content-Type");



    resp.setContentType("application/json");
    resp.getWriter().println("{\"info\":\"Este endpoint solo acepta POST\"}");
}


/* esto es para usar postman o
 • 	Postman
 • 	curl
 • 	tu propio código Java
 • 	una página HTML con fetch 
 */
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
 // Habilitar CORS
    resp.setHeader("Access-Control-Allow-Origin", "*");
    resp.setHeader("Access-Control-Allow-Methods", "GET, POST, OPTIONS");
    resp.setHeader("Access-Control-Allow-Headers", "Content-Type");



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

