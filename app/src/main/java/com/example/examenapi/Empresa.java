package com.example.examenapi;
import com.google.gson.annotations.SerializedName;


public class Empresa {
    @SerializedName("IdEmpresa")
    private int id;
    @SerializedName("Nombre")
    private String nombre;
    @SerializedName("Telefonos")
    private String telefono;
    @SerializedName("Domicilio")
    private String domicilio;
    @SerializedName("Observaciones")
    private String observacion;
    @SerializedName("Contacto")
    private String contacto;
    @SerializedName("Abreviatura")
    private String abreviatura;

    public Empresa(){}

    public Empresa(String nombre, String telefono, String domicilio, String observacion, String contacto, String abreviatura) {
        this.nombre = nombre;
        this.telefono = telefono;
        this.domicilio = domicilio;
        this.observacion = observacion;
        this.contacto = contacto;
        this.abreviatura = abreviatura;
    }

    public Empresa(int id, String nombre, String telefono, String domicilio, String observacion, String contacto, String abreviatura) {
        this.id = id;
        this.nombre = nombre;
        this.telefono = telefono;
        this.domicilio = domicilio;
        this.observacion = observacion;
        this.contacto = contacto;
        this.abreviatura = abreviatura;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getDomicilio() {
        return domicilio;
    }

    public void setDomicilio(String domicilio) {
        this.domicilio = domicilio;
    }

    public String getObservacion() {
        return observacion;
    }

    public void setObservacion(String observacion) {
        this.observacion = observacion;
    }

    public String getContacto() {
        return contacto;
    }

    public void setContacto(String contacto) {
        this.contacto = contacto;
    }

    public String getAbreviatura() {
        return abreviatura;
    }

    public void setAbreviatura(String abreviatura) {
        this.abreviatura = abreviatura;
    }
}
