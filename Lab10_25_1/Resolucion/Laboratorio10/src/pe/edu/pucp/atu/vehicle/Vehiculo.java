package pe.edu.pucp.atu.vehicle;

import pe.edu.pucp.atu.owner.Propietario;
import pe.edu.pucp.atu.register.Registro;

import java.util.Scanner;

public class Vehiculo extends Registro {
    private String placa;
    private String marca;
    private String modelo;
    private int anhoFab;
    private String categoria;
    private Propietario propietario;

    public Vehiculo() {
        placa = "";
        marca = "";
        modelo = "";
        anhoFab = 0;
        categoria = "";
        propietario = new Propietario();
    }


    @Override
    public void cargar(Scanner archivo) {
        if (archivo.hasNext("FIN")) return;
        placa = archivo.next();
        marca = archivo.next();
        modelo = archivo.next();
        anhoFab = archivo.nextInt();
        categoria = archivo.next();
        int dni = archivo.nextInt();
        propietario.setDni(dni);
    }

    @Override
    public void imprimir() {
        System.out.println("Placa: " + placa);
        System.out.println("Marca: " + marca);
        System.out.println("Modelo: " + modelo);
        System.out.println("Año de Fabricación: " + anhoFab);
        System.out.println("Categoría: " + categoria);
    }

    public String getPlaca() {
        return placa;
    }

    public void setPlaca(String placa) {
        this.placa = placa;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public int getAnhoFab() {
        return anhoFab;
    }

    public void setAnhoFab(int anhoFab) {
        this.anhoFab = anhoFab;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public Propietario getPropietario() {
        return propietario;
    }

    public void setPropietario(Propietario propietario) {
        this.propietario = propietario;
    }
}
