package pe.edu.pucp.packmart.purchase;

import pe.edu.pucp.packmart.product.Producto;
import pe.edu.pucp.packmart.register.Registro;
import pe.edu.pucp.packmart.user.Usuario;

import java.util.Scanner;

public abstract class Compra extends Registro {


    private int idUsuario;
    private int idProducto;
    private int cantidad;
    private Usuario usuario;
    private Producto producto;

    public Compra() {
        this.idUsuario = 0;
        this.idProducto = 0;
        this.cantidad = 0;
        this.usuario = null;
        this.producto = null;
    }


    @Override
    public boolean leer(Scanner arch) {
        idUsuario = arch.nextInt();
        idProducto = arch.nextInt();
        cantidad = arch.nextInt();

        return true;
    }

    @Override
    public void imprimir() {

        System.out.printf("   - %-13s | ", getTipo());
        producto.imprimir();
        System.out.printf(" | Cant: %-3d | P.Unit:  %6.2f | Subtotal: %8.2f | %-15s | Final: %8.2f\n", cantidad,
                producto.getPrecio(), calcularSubtotal(), getDescripcionAjuste(), calcularPrecioFinal());
    }

    public double calcularSubtotal() {
        return producto.getPrecio() * cantidad;
    };

    public abstract String getTipo();
    public abstract String getDescripcionAjuste();
    public abstract double calcularPrecioFinal();


    public int getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(int idUsuario) {
        this.idUsuario = idUsuario;
    }

    public int getIdProducto() {
        return idProducto;
    }

    public void setIdProducto(int idProducto) {
        this.idProducto = idProducto;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }

    public Producto getProducto() {
        return producto;
    }

    public void setProducto(Producto producto) {
        this.producto = producto;
    }
}
