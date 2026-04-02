package dao;

import domain.Musician;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MusicianDbDAO implements RepositoryDAO<Musician> {

    private static final String SELECT_ALL = "SELECT * FROM musicians";
    private static final String INSERT = "INSERT INTO musicians(fullname, stagename, birthdate, country) VALUES(?,?,?,?)";

    private ConnectionBuilder builder = new DbConnectionBuilder();

    @Override
    public Long insert(Musician m) throws Exception {
        try (Connection con = builder.getConnection();
             PreparedStatement ps = con.prepareStatement(INSERT, new String[]{"id"})) {

            ps.setString(1, m.getFullName());
            ps.setString(2, m.getStageName());
            ps.setString(3, m.getBirthDate());
            ps.setString(4, m.getCountry());

            ps.executeUpdate();

            ResultSet rs = ps.getGeneratedKeys();
            if (rs.next()) return rs.getLong(1);
        }
        return null;
    }

    @Override
    public void update(Musician obj) {}

    @Override
    public void delete(Long id) {}

    @Override
    public Musician findById(Long id) { return null; }

    @Override
    public List<Musician> findAll() throws Exception {

        List<Musician> list = new ArrayList<>();

        try (Connection con = builder.getConnection();
             PreparedStatement ps = con.prepareStatement(SELECT_ALL);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Musician m = new Musician();
                m.setId(rs.getLong("id"));
                m.setFullName(rs.getString("fullname"));
                m.setStageName(rs.getString("stagename"));
                m.setBirthDate(rs.getString("birthdate"));
                m.setCountry(rs.getString("country"));
                list.add(m);
            }
        }
        return list;
    }
}