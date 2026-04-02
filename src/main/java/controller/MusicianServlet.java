package controller;

import dao.MusicianDbDAO;
import domain.Musician;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;

@WebServlet("/musician")
public class MusicianServlet extends HttpServlet {

    private MusicianDbDAO dao = new MusicianDbDAO();

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String deleteId = request.getParameter("deleteId");
        String editId = request.getParameter("editId");

        try {
            if (deleteId != null) {
                dao.delete(Long.parseLong(deleteId));
                response.sendRedirect("musician");
                return;
            }

            if (editId != null) {
                Musician m = dao.findAll().stream()
                        .filter(x -> x.getId().equals(Long.parseLong(editId)))
                        .findFirst().orElse(null);

                request.setAttribute("editMusician", m);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        request.getRequestDispatcher("/views/musician.jsp").forward(request, response);
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String id = request.getParameter("id");

        String fullName = request.getParameter("fullName");
        String stageName = request.getParameter("stageName");
        String birthDate = request.getParameter("birthDate");
        String country = request.getParameter("country");

        try {
            if (id != null && !id.isEmpty()) {
                dao.update(new Musician(Long.parseLong(id), fullName, stageName, birthDate, country));
            } else {
                dao.insert(new Musician(fullName, stageName, birthDate, country));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        response.sendRedirect("musician");
    }
}