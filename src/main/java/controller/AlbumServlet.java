package controller;

import dao.AlbumDbDAO;
import domain.Album;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet("/album")
public class AlbumServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private AlbumDbDAO dao = new AlbumDbDAO();

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.getRequestDispatcher("/views/album.jsp")
                .forward(request, response);
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String title = request.getParameter("title");
        String year = request.getParameter("year");
        String tracks = request.getParameter("tracks");

        Album a = new Album(
                title,
                year,
                Integer.parseInt(tracks),
                1L 
        );

        try {
            dao.insert(a);
        } catch (Exception e) {
            e.printStackTrace();
        }

        response.sendRedirect("album");
    }
}