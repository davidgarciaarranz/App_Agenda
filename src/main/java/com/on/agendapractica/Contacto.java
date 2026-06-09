package com.on.agendapractica;

public class Contacto {

    private int idContacto;
    private String nombre;
    private String tf;

    public Contacto() {
    }

    public Contacto(String nombre, String tf) {
        this.nombre = nombre;
        this.tf = tf;
    }

    public int getIdContacto() {
        return idContacto;
    }

    public String getNombre() {
        return nombre;
    }

    public String getTf() {
        return tf;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setTf(String tf) {
        this.tf = tf;
    }

    @Override
    public String toString() {
        return "Contacto{" + "idContacto=" + idContacto + ", nombre=" + nombre + ", tf=" + tf + '}';
    }

}
