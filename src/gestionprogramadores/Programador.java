package gestionprogramadores;

import java.util.ArrayList;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
/**
 *
 * @author steph
 */
public class Programador {

    private String nombre;
    private String dni;
    private ArrayList<Perfil> perfiles;

    public Programador(String nombre, String dni, ArrayList<Perfil> perfiles) {
        this.nombre = nombre;
        this.dni = dni;
        this.perfiles = new ArrayList<>();
    }

    public String getNombre() {
        return nombre;
    }

    public String getDni() {
        return dni;
    }

    public ArrayList<Perfil> getPerfiles() {
        return perfiles;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setDni(String dni) {
        this.dni = dni;
    }

    public void setPerfiles(ArrayList<Perfil> perfiles) {
        this.perfiles = perfiles;
    }

    public boolean insertarPerfil(Perfil nuevoPerfil) {
        if (this.perfiles.size() < 3){
            this.perfiles.add(nuevoPerfil);
            return true;
        } else {
            return false;
        }
        
    }

    @Override
    public String toString() {
        for (Perfil perfil : perfiles) {
            if (perfiles != null) {
                perfiles.toString();
            }
        }
        return "Programador \nNombre: " + nombre + "\ndni: " + dni + "\nPerfiles: " + perfiles;
    }

}
