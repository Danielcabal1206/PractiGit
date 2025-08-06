package model;


import java.util.Date;

public class Cajero {

    private Date fechaRegistro;
    private String nombre;
    private int  edad;
    private String relacion;

    public Cajero(Date fechaRegistro, String nombre, int edad, String relacion) {
        this.fechaRegistro = fechaRegistro;
        this.nombre = nombre;
        this.edad = edad;
        this.relacion = relacion;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public String getRelacion() {
        return relacion;
    }

    public void setRelacion(String relacion) {
        this.relacion = relacion;
    }

    public Date getFechaRegistro() {
        return fechaRegistro;
    }

    public void setFechaRegistro(Date fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
    }
}
