package com.tareas.veterinaria1.modelo;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class MascotaDAO {


    //Método simple para guardar un perro
    public boolean guardarPerro(Perro perro){
        String sql = "INSERT INTO mascotas(tipo,nombre,edad,atributo_extra) VALUES(?,?,?,?)";

        //El try-with-resource cierra la conexion automaticamente
        try(Connection con = ConexionDB.conectar();//
            //Despues de ejecutar el INSERT , debe recuperar los valores de las columnas que la base de datos genera
            //automaticamente
            PreparedStatement ps = con.prepareStatement(sql,PreparedStatement.RETURN_GENERATED_KEYS)){
            ps.setString(1,"Perro");
            ps.setString(2,perro.getNombre());
            ps.setInt(3,perro.getEdad());
            ps.setString(4,perro.getRaza());

            ps.executeUpdate();
            return true;
        }catch(SQLException ex){
            System.out.println("Error al guardar: " + ex.getMessage());
            return false;
        }

    }

    //Metodo para editar un registro
    public boolean editarPerro(Perro perro){
        String sql = "UPDATE mascotas SET nombre = ?, edad = ?,atributo_extra = ? WHERE id = ? AND tipo = 'Perro'";

        try(Connection con = ConexionDB.conectar();
            PreparedStatement ps = con.prepareStatement(sql)){
            ps.setString(1,perro.getNombre());
            ps.setInt(2,perro.getEdad());
            ps.setString(3,perro.getRaza());
            ps.setInt(4,perro.getId());

            int filasActualizadas = ps.executeUpdate();
            return filasActualizadas > 0;
        } catch (SQLException ex){
            System.out.println("Error al editar: " + ex.getMessage());
            return false;
        }
    }


    public boolean eliminarMascota(int id){
        String sql = "DELETE FROM mascotas WHERE id = ?";

        try(Connection con = ConexionDB.conectar();
            PreparedStatement ps = con.prepareStatement(sql)){

            ps.setInt(1,id);
            int filasEliminadas = ps.executeUpdate();
            return filasEliminadas > 0;

        }catch(SQLException ex){
            System.out.println("Error al eliminar: " + ex.getMessage());
            return false;
        }
    }



}
