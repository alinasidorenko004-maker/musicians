package controller;

import dao.AlbumDbDAO;
import domain.Album;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;

@WebServlet("/album")
public class AlbumServlet extends HttpServlet {

    private AlbumDbDAO dao = new AlbumDbDAO();

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String deleteId = request.getParameter("deleteId");
        String editId = request.getParameter("editId");

        try {
            if (deleteId != null) {
                dao.delete(Long.parseLong(deleteId));
                response.sendRedirect("album");
                return;
            }

            if (editId != null) {
                Album a = dao.findAll().stream()
                        .filter(x -> x.getId().equals(Long.parseLong(editId)))
                        .findFirst().orElse(null);

                request.setAttribute("editAlbum", a);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        request.getRequestDispatcher("/views/album.jsp").forward(request, response);
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String id = request.getParameter("id");

        String title = request.getParameter("title");
        String year = request.getParameter("year");
        String tracks = request.getParameter("tracks");

        try {
            if (id != null && !id.isEmpty()) {
                dao.update(new Album(Long.parseLong(id), title, year, Integer.parseInt(tracks), 1L));
            } else {
                dao.insert(new Album(title, year, Integer.parseInt(tracks), 1L));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        response.sendRedirect("album");
    }
}