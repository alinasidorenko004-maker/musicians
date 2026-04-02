package controller;

import dao.MusicianDbDAO;
import domain.Musician;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet("/musician")
public class MusicianServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private MusicianDbDAO dao = new MusicianDbDAO();

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.getRequestDispatcher("/views/musician.jsp")
                .forward(request, response);
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String fullName = request.getParameter("fullName");
        String stageName = request.getParameter("stageName");
        String birthDate = request.getParameter("birthDate");
        String country = request.getParameter("country");

        Musician m = new Musician(fullName, stageName, birthDate, country);

        try {
            dao.insert(m);
        } catch (Exception e) {
            e.printStackTrace();
        }

        response.sendRedirect("musician");
    }
}