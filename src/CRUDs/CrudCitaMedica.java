package CRUDs;

import POJOs.Cita_medica;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import procedimiento_parcial.Conexion;

public class CrudCitaMedica {
    public void guardarDato(Cita_medica cita_medica){
        String sql="INSERT INTO cita_medica_62 (ESTADO,NOMBRE_62,DIRECCION_62,PUESTO_62) values (?,?,?,?,?,?,?)";
        try(Connection c=Conexion.getConexion();
                PreparedStatement ps=(PreparedStatement)c.prepareStatement(sql);
                ){
            ps.setBoolean(1, true);
            ps.setString(2, cita_medica.getNombre());  
            ps.setString(3, cita_medica.getDireccion()); 
            ps.setString(4, cita_medica.getPuesto()); 
            ps.executeUpdate();
            System.out.println("Registro Ingresado");
            
        }catch(SQLException e){
            System.out.println("Error al insetar"+e);
        }      
    }
    public void modificarDato(Cita_medica cita_medica){
            String sql="UPDATE cita_medica_62 SET (CODIGO_CITA_MEDICA_62,ESTADO,NOMBRE_62,DIRECCION_62,PUESTO_62) values (?,?,?,?,?,?,?)";
        try(Connection c=Conexion.getConexion();
                PreparedStatement ps=(PreparedStatement)c.prepareStatement(sql);
                ){
            ps.setInt(1, cita_medica.getCodigoCitaMedica());
            ps.setBoolean(2, true);
            ps.setString(2, cita_medica.getNombre());  
            ps.setString(3, cita_medica.getDireccion()); 
            ps.setString(4, cita_medica.getPuesto()); 
            ps.executeUpdate();
            System.out.println("Registro Acutualizado");
            
        }catch(SQLException e){
            System.out.println("Error al actualizar"+e);
        }      
    }
    public void anularDato(Cita_medica cita_medica){
            String sql="DELETE FROM cita_medica_62 WHERE CODIGO_CITA_MEDICA_62 = ? ";
        try(Connection c=Conexion.getConexion();
                PreparedStatement ps=(PreparedStatement)c.prepareStatement(sql);
                ){
            ps.setInt(1, cita_medica.getCodigoCitaMedica());
            
            int filaAfectada = ps.executeUpdate();
            
            System.out.println("Registro anulado");
            
        }catch(SQLException e){
            System.out.println("Error no se pudo encontrar el registro"+e);
        }      
    }
    public void eliminarDato(Cita_medica cita_medica){
            String sql="DELETE FROM cita_medica_62 WHERE CODIGO_CITA_MEDICA_62 = ? ";
        try(Connection c=Conexion.getConexion();
                PreparedStatement ps=(PreparedStatement)c.prepareStatement(sql);
                ){
            ps.setInt(1, cita_medica.getCodigoCitaMedica());
            
            int filaAfectada = ps.executeUpdate();
            
            System.out.println("Registro elimindao");
            
        }catch(SQLException e){
            System.out.println("Error no se pudo encontrar el registro"+e);
        }      
    }
    
    public List<Cita_medica>mostrarDato(){
        List<Cita_medica>lista=new ArrayList<>();
        String sql="select * from cita_medica_62 order by CODIGO_CITA_MEDICA_62 desc";
        try (Connection c=Conexion.getConexion();
            PreparedStatement ps=c.prepareStatement(sql);
                ResultSet rs=ps.executeQuery();
            ){
            while(rs.next()){
               Cita_medica cita_medica=new Cita_medica();
               cita_medica.setCodigoCitaMedica(rs.getInt("CODIGO_CITA_MEDICA_62"));
               cita_medica.setEstado(rs.getBoolean("ESTADO_62"));
               cita_medica.setNombre(rs.getString("NOMBRE_62"));
               cita_medica.setDireccion(rs.getString("DIRECCION_62"));
               cita_medica.setPuesto(rs.getString("PUESTO_62"));            
               
               lista.add(cita_medica);
               
            }  
            
        }catch(SQLException e){
            System.out.println("Error al mostrar la tabla "+e);
        }
        return lista;
    }      
}

