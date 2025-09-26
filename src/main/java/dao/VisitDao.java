package dao;

import interfaces.IVisit;
import models.Visit;
import util.Conexion;

import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.ArrayList;

public class VisitDao implements IVisit {
    @Override
    public void agregar(Visit visita) {
        try{
            String sql = "INSERT INTO visit (visitor_name, visitor_document, visitor_email, host_name, reason) VALUES (?, ?, ?, ?, ?)";
         PreparedStatement ps = Conexion.getConnection().prepareStatement(sql);
            ps.setString(1, visita.getVisitor_name());
            ps.setString(2, visita.getVisitor_document());
            ps.setString(3, visita.getVisitor_email());
            ps.setString(4, visita.getHost_name());
            ps.setString(5, visita.getReason());
            ps.executeUpdate();
            ps.close();
            System.out.println("Visita agregada correctamente");
        }catch(SQLException e){
            System.out.println("Error al agregar visita: " + e.getMessage());
        }
    }

    @Override
    public ArrayList<Visit> obtenerVisitas() {
        ArrayList<Visit> visitas = new ArrayList<>();
        try{
            String sql = "SELECT * FROM visit ORDER BY visitor_name ASC";
            PreparedStatement ps = Conexion.getConnection().prepareStatement(sql);
            var rs = ps.executeQuery();
            while(rs.next()){
                Visit visita = new Visit();
                visita.setId(rs.getLong("id"));
                visita.setVisitor_name(rs.getString("visitor_name"));
                visita.setVisitor_document(rs.getString("visitor_document"));
                visita.setVisitor_email(rs.getString("visitor_email"));
                visita.setHost_name(rs.getString("host_name"));
                visita.setReason(rs.getString("reason"));
                visitas.add(visita);
            }

        }catch (SQLException ex){
            System.out.println("Error al obtener visitas: " + ex.getMessage());

        }
return  visitas;

    }
}
