package gestionprogramadores;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author steph
 */
public class Perfil {
    private String nombrePerfil;
    private String nivel;
    private boolean certificacion;

    public Perfil(String nombrePerfil, String nivel, boolean certificacion) {
        this.nombrePerfil = nombrePerfil;
        this.nivel = nivel;
        this.certificacion = certificacion;
    }

    public String getNombrePerfil() {
        return nombrePerfil;
    }

    public String getNivel() {
        return nivel;
    }

    public boolean isCertificacion() {
        return certificacion;
    }

    public void setNombrePerfil(String nombrePerfil) {
        this.nombrePerfil = nombrePerfil;
    }

    public void setNivel(String nivel) {
        this.nivel = nivel;
    }

    public void setCertificacion(boolean certificacion) {
        this.certificacion = certificacion;
    }

    @Override
    public String toString() {
        return "\nPerfil:" + nombrePerfil + "\nNivel: " + nivel + "\nCertificacion: " + certificacion;
    }
    
    
    
    
}
