package pe.edu.pucp.atu.owner;

import pe.edu.pucp.atu.register.Registro;

import java.util.Scanner;

public class Propietario extends Registro {

    private int dni;
    private String nombre;
    private String apellidos;
    private String direccion;


    public Propietario() {
        dni = 0;
        nombre = "";
        apellidos = "";
        direccion = "";
    }

    @Override
    public void cargar(Scanner archivo) {
        if (archivo.hasNext("FIN")) return;
        dni = archivo.nextInt();
        nombre = archivo.next();
        apellidos = archivo.next();
        direccion = archivo.next();

    }

    @Override
    public void imprimir() {
        System.out.println("DNI: " + dni);
        System.out.println("Nombres: " + nombre);
        System.out.println("Apellidos: " + apellidos);
        System.out.println("Dirección: " + direccion);
    }


    public int getDni() {
        return dni;
    }

    public void setDni(int dni) {
        this.dni = dni;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellidos() {
        return apellidos;
    }

    public void setApellidos(String apellidos) {
        this.apellidos = apellidos;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }
}
