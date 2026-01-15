
import gestionprogramadores.EmpleadoRRHH;
import gestionprogramadores.Perfil;
import gestionprogramadores.Programador;
import java.util.ArrayList;
import java.util.Scanner;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
/**
 *
 * @author steph
 */
public class Empresa {

    private static EmpleadoRRHH empleado;
    private static ArrayList<Programador> programadores = new ArrayList<>();

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner sc = new Scanner(System.in);
        System.out.println("Ingrese datos de empleado");
        System.out.println("Nombre: ");
        String nombreEmpleado = sc.nextLine();
        System.out.println("Apellido: ");
        String apellidoEmpleado = sc.nextLine();

        empleado = new EmpleadoRRHH(nombreEmpleado, apellidoEmpleado);

        System.out.println(empleado.toString());
        System.out.println();
        int opc;
        do {
            opc = menu();
            switch (opc) {
                case 1:
                    insertarProgramador();
                    break;

                case 2:
                    System.out.println("Inserte DNI del programador");
                    String dniInsertarPerfil = sc.nextLine();
                    insertarPerfil(dniInsertarPerfil);
                    break;

                case 3:
                    System.out.println("Inserte DNI del programador");
                    String dniMostrarProgramador = sc.nextLine();
                    mostrarProgramador(dniMostrarProgramador);
                    break;

                case 4:
                    System.out.println("Inserte nombre de perfil");
                    String perfilContarProgramadores = sc.nextLine();
                    int total = contarProgramadores(perfilContarProgramadores);
                    System.out.println("Total de perfiles " + perfilContarProgramadores + " " + total);
                    break;

                case 5:
                    System.out.println("Inserte nivel");
                    String nivelProgramadores = sc.nextLine();
                    mostrarProgramadoresCertificados(nivelProgramadores);
                    break;

                case 6:
                    salir();
                    break;
            }
        } while (opc != 6);

    }

    public static int menu() {
        Scanner sc = new Scanner(System.in);
        System.out.println("GESTION DE PROGRAMADORES");
        System.out.println("1. Introducir programador");
        System.out.println("2. Agregar perfil a un programador");
        System.out.println("3. Mostrar los datos de un programador");
        System.out.println("4. Mostrar numero de programadores por perfil");
        System.out.println("5. Mostrar programadores por nivel de experiencia certificados");
        System.out.println("6. Salir del programa");
        int opc = sc.nextInt();
        System.out.println();
        return opc;
    }

    public static void insertarProgramador() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Introduzca nombre:");
        String nombre = sc.nextLine();
        System.out.println("Introduzca DNI: ");
        String dni = sc.nextLine();

        programadores.add(new Programador(nombre, dni, new ArrayList<>()));
    }

    public static void insertarPerfil(String dniInsertarPerfil) {
        Scanner sc = new Scanner(System.in);
        boolean existe = false;
        for (Programador programador : programadores) {
            if (programador.getDni().equalsIgnoreCase(dniInsertarPerfil)) {
                existe = true;
                System.out.println("Inserte perfil del programador: ");
                String nombrePerfil = sc.nextLine();
                System.out.println("Nivel: ");
                String nivel = sc.nextLine();
                System.out.println("Certificacion (si | no)");
                String certificacion = sc.nextLine();

                boolean tieneCert = false;
                if (certificacion.equalsIgnoreCase("si")) {
                    tieneCert = true;
                    Perfil nuevoPerfil = new Perfil(nombrePerfil, nivel, tieneCert);
                    boolean ok = programador.insertarPerfil(nuevoPerfil);
                    programador.getPerfiles().add(nuevoPerfil);
                    if (ok) {
                        System.out.println("Se ha agragado un perfil nuevo");
                    } else {
                        System.out.println("Has superado el limite de perfiles");
                    }

                } else if (certificacion.equalsIgnoreCase("no")) {
                    tieneCert = false;
                    Perfil nuevoPerfil = new Perfil(nombrePerfil, nivel, tieneCert);
                    boolean ok = programador.insertarPerfil(nuevoPerfil);
                    programador.getPerfiles().add(nuevoPerfil);
                    if (ok) {
                        System.out.println("Se ha agragado un perfil nuevo");
                    } else {
                        System.out.println("Has superado el limite de perfiles");
                    }

                }
                break;
            }
        }

        if (!existe) {
            System.err.println("Programador no existe");
        }

    }

    public static void mostrarProgramador(String dniMostrarProgramador) {
        Scanner sc = new Scanner(System.in);
        boolean existe = false;
        for (Programador programador : programadores) {
            if (programador.getDni().equalsIgnoreCase(dniMostrarProgramador)) {
                System.out.println(programador.toString());
                existe = true;
                break;
            }
        }

        if (!existe) {
            System.err.println("Programador no existe");
        }

    }

    public static int contarProgramadores(String perfilContarProgramadores) {
        int perfilBuscado = 0;

        for (Programador programador : programadores) {
            for (Perfil perfil : programador.getPerfiles()) {
                if (perfil.getNombrePerfil().equalsIgnoreCase(perfilContarProgramadores)) {
                    perfilBuscado++;
                    break;
                }
            }
        }
        return perfilBuscado;
    }

    public static void mostrarProgramadoresCertificados(String nivelProgramadores) {
        boolean tienen = false;
        for (Programador programador : programadores) {
            for (Perfil perfil : programador.getPerfiles()) {
                if (perfil.getNivel().equalsIgnoreCase(nivelProgramadores) && perfil.isCertificacion()) {
                    System.out.println("- " + programador.getNombre());
                    tienen = true;
                    break;
                }
            }

        }

        if (!tienen) {
            System.out.println("No se encontraron programadores con esos criterios.");
        }

    }

    public static void salir() {
        System.out.println("Sesion finalizada");

    }

}
 