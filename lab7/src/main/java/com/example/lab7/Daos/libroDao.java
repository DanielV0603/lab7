package com.example.lab7.Daos;

import com.example.lab7.Beans.*;

import java.sql.*;
import java.util.ArrayList;

public class libroDao extends DaoBase{

    public ArrayList<libro> lista(){
        ArrayList<libro> list = new ArrayList<>();

        String sql = "select * from libro l " +
                "inner join editorial e on e.id = l.genero_id " +
                "inner join genero g on g.id = g.genero_id";
        try (Connection conn = getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                libro libro = new libro();
                libro.setId(rs.getInt("id"));
                libro.setTitulo(rs.getString("titulo"));
                libro.setAutor(rs.getString("autor"));
                libro.setPaginas(rs.getInt("paginas"));
                libro.setPremios(rs.getInt("premios"));

                genero genero = new genero();
                genero.setId(rs.getInt("genero"));
                genero.setNombre(rs.getString("nombre"));
                libro.setGenero_id(genero);

                editorial editorial = new editorial();
                editorial.setId(rs.getInt("editorial"));
                editorial.setNombre(rs.getString("nombre"));
                libro.setEditorial_id(editorial);

                list.add(libro);
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return list;
    }

    public ArrayList<editorial> listaEditorial(){
        ArrayList<editorial> list = new ArrayList<>();
        String sql = "select * from editorial e";

        try (Connection conn = getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                editorial editorial = new editorial();
                editorial.setId(rs.getInt("editorial"));
                editorial.setNombre(rs.getString("nombre"));

                list.add(editorial);
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return list;
    }

    public ArrayList<genero> listaGenero(){
        ArrayList<genero> list = new ArrayList<>();
        String sql = "select * from genero e";

        try (Connection conn = getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                genero genero = new genero();
                genero.setId(rs.getInt("genero"));
                genero.setNombre(rs.getString("nombre"));
                list.add(genero);
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return list;
    }


    @Override
    public void insertar(libro libro) {
        String sql = "INSERT INTO libro (id, titulo, autor, paginas, premios, genero_id, editorial_id) VALUES (?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, libro.getId());
            pstmt.setString(2, libro.getTitulo());
            pstmt.setString(3, libro.getAutor());
            pstmt.setInt(4, libro.getPaginas());
            pstmt.setInt(5, libro.getPremios());
            pstmt.setInt(6, libro.getGenero_id().getId());
            pstmt.setInt(7, libro.getEditorial_id().getId());

            pstmt.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void borrar(int id) {
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement("DELETE FROM libro WHERE id = ?")) {

            pstmt.setInt(1, id);
            pstmt.executeUpdate();

        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }
}
