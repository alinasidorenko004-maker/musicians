package dao;

import domain.Album;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AlbumDbDAO implements RepositoryDAO<Album> {

    private static final String SELECT_ALL = "SELECT * FROM albums";
    private static final String INSERT = "INSERT INTO albums(title, releaseyear, trackcount, musician_id) VALUES(?,?,?,?)";

    private ConnectionBuilder builder = new DbConnectionBuilder();

    @Override
    public Long insert(Album a) throws Exception {
        try (Connection con = builder.getConnection();
             PreparedStatement ps = con.prepareStatement(INSERT, new String[]{"id"})) {

            ps.setString(1, a.getTitle());
            ps.setString(2, a.getReleaseYear());
            ps.setInt(3, a.getTrackCount());
            ps.setLong(4, a.getMusicianId());

            ps.executeUpdate();

            ResultSet rs = ps.getGeneratedKeys();
            if (rs.next()) return rs.getLong(1);
        }
        return null;
    }

    @Override
    public void update(Album obj) {}

    @Override
    public void delete(Long id) {}

    @Override
    public Album findById(Long id) { return null; }

    @Override
    public List<Album> findAll() throws Exception {

        List<Album> list = new ArrayList<>();

        try (Connection con = builder.getConnection();
             PreparedStatement ps = con.prepareStatement(SELECT_ALL);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Album a = new Album();
                a.setId(rs.getLong("id"));
                a.setTitle(rs.getString("title"));
                a.setReleaseYear(rs.getString("releaseyear"));
                a.setTrackCount(rs.getInt("trackcount"));
                a.setMusicianId(rs.getLong("musician_id"));
                list.add(a);
            }
        }
        return list;
    }
}