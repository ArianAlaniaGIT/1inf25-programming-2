package pe.edu.pucp.packmart.product;

import pe.edu.pucp.packmart.register.Registro;

import java.util.Scanner;

public class Producto extends Registro {
    private int id;
    private String nombre;
    private double precio;


    public Producto() {
        this.id = 0;
        this.nombre = "";
        this.precio = 0.0;
    }

    @Override
    public boolean leer(Scanner arch) {
        if (arch.hasNext("FIN")) return false;
        id = arch.nextInt();
        nombre = arch.next();
        precio = arch.nextDouble();

        return true;
    }

    @Override
    public void imprimir() {
        System.out.printf("%-7d %-26s ", id, nombre);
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

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }
}
