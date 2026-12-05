package pe.edu.pucp.packmart.user;

import pe.edu.pucp.packmart.purchase.Compra;
import pe.edu.pucp.packmart.register.Registro;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Usuario extends Registro {

    private int id;
    private String nombreCompleto;
    private int dni;
    private String telefono;
    private String email;
    private List<Compra> compras;


    public Usuario() {
        this.id = 0;
        this.nombreCompleto = "";
        this.dni = 0;
        this.telefono = "";
        this.email = "";
        this.compras = new ArrayList<>();
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombreCompleto() {
        return nombreCompleto;
    }

    public void setNombreCompleto(String nombreCompleto) {
        this.nombreCompleto = nombreCompleto;
    }

    public int getDni() {
        return dni;
    }

    public void setDni(int dni) {
        this.dni = dni;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public List<Compra> getCompras() {
        return compras;
    }

    public void setCompras(List<Compra> compras) {
        this.compras = compras;
    }


    @Override
    public boolean leer(Scanner arch) {
        if (arch.hasNext("FIN")) return false;
        id = arch.nextInt();
        nombreCompleto = arch.next();
        dni = arch.nextInt();
        telefono = arch.next();
        email = arch.next();

        return true;
    }

    @Override
    public void imprimir() {
        System.out.printf("%d      %-30s      %d      %s      %s\n",id,nombreCompleto,dni,telefono,email);
        System.out.printf("%11s\n", "Compras: ");

        double total = 0;

        for (Compra com: compras) {
            com.imprimir();
            total += com.calcularPrecioFinal();
        }
        System.out.printf("Costo total: %.2f\n", total);
    }
}
