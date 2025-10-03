package com.contra.creador;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class MiServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String nombre = req.getParameter("nombre");
        String apellido = req.getParameter("apellido");
        String fecha = req.getParameter("fecha");
        
        if (nombre == null || apellido == null || fecha == null ||
            nombre.length() < 2 || apellido.length() < 2 || fecha.length() < 10) {
            resp.sendError(HttpServletResponse.SC_BAD_REQUEST, "Parámetros inválidos.");
            return;
        }

        String parte1 = nombre.substring(0, 2);
        String parte2 = apellido.substring(apellido.length() - 2);
        String parte3 = fecha.substring(2, 4);
        String parte4 = fecha.substring(5, 7);
        String parte5 = fecha.substring(8, 10);

        String resultado = parte1 + parte2 + parte3 + parte4 + parte5;

        resp.setContentType("text/html; charset=UTF-8");
        PrintWriter out = resp.getWriter();
        out.println("<!DOCTYPE html>");
        out.println("<html lang='es'>");
        out.println("<head>");
        out.println("<meta charset='UTF-8'>");
        out.println("<title>Resultado</title>");
        out.println("<style>");
        out.println("body { font-family: Arial, sans-serif; background-color: #f0f0f0; padding: 30px; }");
        out.println(".container { background-color: #fff; padding: 20px; border-radius: 10px; box-shadow: 0 0 10px rgba(0,0,0,0.1); }");
        out.println("h1 { color: #333; }");
        out.println("</style>");
        out.println("</head>");
        out.println("<body>");
        out.println("<div class='container'>");
        out.println("<h1>Resultado generado: <span style='color:blue;'>" + resultado + "</span></h1>");
        out.println("</div>");
        out.println("</body></html>");
    }
}
