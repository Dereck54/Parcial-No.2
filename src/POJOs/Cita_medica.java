/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package POJOs;

/**
 *
 * @author Luis Villatoro
 */
public class Cita_medica {
    private Integer codigoCitaMedica;
    private boolean estado;
    private String nombre;
    private String direccion;
    private String puesto;

    public Cita_medica() {
    }

    /**
     * @return the codigoCitaMedica
     */
    public Integer getCodigoCitaMedica() {
        return codigoCitaMedica;
    }

    /**
     * @param codigoCitaMedica the codigoCitaMedica to set
     */
    public void setCodigoCitaMedica(Integer codigoCitaMedica) {
        this.codigoCitaMedica = codigoCitaMedica;
    }

    /**
     * @return the estado
     */
    public boolean isEstado() {
        return estado;
    }

    /**
     * @param estado the estado to set
     */
    public void setEstado(boolean estado) {
        this.estado = estado;
    }

    /**
     * @return the nombre
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * @param nombre the nombre to set
     */
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    /**
     * @return the direccion
     */
    public String getDireccion() {
        return direccion;
    }

    /**
     * @param direccion the direccion to set
     */
    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    /**
     * @return the puesto
     */
    public String getPuesto() {
        return puesto;
    }

    /**
     * @param puesto the puesto to set
     */
    public void setPuesto(String puesto) {
        this.puesto = puesto;
    }
    
}
