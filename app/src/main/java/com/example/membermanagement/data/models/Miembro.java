package com.example.membermanagement.data.models;

import java.io.Serializable;
import java.util.Date;

public class Miembro implements Serializable {

    private String idMiembro;
    private String numCedula;
    private String nombres;
    private String apellidos;
    private Date fechaNacimiento;
    private String lugarExpedicion;
    private String genero;
    private String direccion;
    private Date vigenciaCedula;
    private String fotoCedulaUrl;
    private String estado;
    private Date fechaRegistro;
    private String idUsuarioRegistra;

    public Miembro() {}

    public String getIdMiembro() { return idMiembro; }
    public void setIdMiembro(String idMiembro) { this.idMiembro = idMiembro; }

    public String getNumCedula() { return numCedula; }
    public void setNumCedula(String numCedula) { this.numCedula = numCedula; }

    public String getNombres() { return nombres; }
    public void setNombres(String nombres) { this.nombres = nombres; }

    public String getApellidos() { return apellidos; }
    public void setApellidos(String apellidos) { this.apellidos = apellidos; }

    public Date getFechaNacimiento() { return fechaNacimiento; }
    public void setFechaNacimiento(Date fechaNacimiento) { this.fechaNacimiento = fechaNacimiento; }

    public String getLugarExpedicion() { return lugarExpedicion; }
    public void setLugarExpedicion(String lugarExpedicion) { this.lugarExpedicion = lugarExpedicion; }

    public String getGenero() { return genero; }
    public void setGenero(String genero) { this.genero = genero; }

    public String getDireccion() { return direccion; }
    public void setDireccion(String direccion) { this.direccion = direccion; }

    public Date getVigenciaCedula() { return vigenciaCedula; }
    public void setVigenciaCedula(Date vigenciaCedula) { this.vigenciaCedula = vigenciaCedula; }

    public String getFotoCedulaUrl() { return fotoCedulaUrl; }
    public void setFotoCedulaUrl(String fotoCedulaUrl) { this.fotoCedulaUrl = fotoCedulaUrl; }

    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }

    public Date getFechaRegistro() { return fechaRegistro; }
    public void setFechaRegistro(Date fechaRegistro) { this.fechaRegistro = fechaRegistro; }

    public String getIdUsuarioRegistra() { return idUsuarioRegistra; }
    public void setIdUsuarioRegistra(String idUsuarioRegistra) { this.idUsuarioRegistra = idUsuarioRegistra; }

    public String getNombreCompleto() {
        return (nombres != null ? nombres : "") + " " + (apellidos != null ? apellidos : "");
    }
}