package pe.edu.pucp.packmart.mainPlatform;

import pe.edu.pucp.packmart.product.Producto;
import pe.edu.pucp.packmart.purchase.Compra;
import pe.edu.pucp.packmart.purchase.CompraEfectivo;
import pe.edu.pucp.packmart.purchase.CompraTransferencia;
import pe.edu.pucp.packmart.purchase.CompraYape;
import pe.edu.pucp.packmart.register.Registro;
import pe.edu.pucp.packmart.user.Usuario;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class PlataformaWeb {

    private List<Usuario> usuarios;
    private List<Producto> productos;
    private List<Compra> compras;
    private Scanner archivo;


    public PlataformaWeb(String nombArch) throws FileNotFoundException {
        usuarios = new ArrayList<>();
        productos = new ArrayList<>();
        compras = new ArrayList<>();
        archivo = new Scanner(new File(nombArch));
    }

    public void cargarDatos() {

        this.cargarUsuarios();
        this.cargarProductos();
        this.cargarCompras();

    }

    public void cargarUsuarios() {
        Registro registro1;

        while(true) {
            registro1 = new Usuario();
            if (!registro1.leer(archivo)) break;
            usuarios.add((Usuario) registro1);
        }

        String cadena = archivo.next();
    }

    public void cargarProductos() {
        Registro registro2;

        while(true) {
            registro2 = new Producto();
            if (!registro2.leer(archivo)) break;
            productos.add((Producto) registro2);
        }

        String cadena = archivo.next();
    }

    public void cargarCompras() {
        while(archivo.hasNext()) {
            String tipo = archivo.next();
            Compra registro3 = switch (tipo) {
                case "YAPE" -> new CompraYape();
                case "TRANSFERENCIA" -> new CompraTransferencia();
                case "EFECTIVO" -> new CompraEfectivo();
                default -> null;
            };

            if (registro3 != null) {
                boolean leido = registro3.leer(archivo);
            }

            if (registro3 != null) {
                ubicarProducto(registro3);
            }

            compras.add((Compra) registro3);
        }
    }

    public void ubicarProducto(Compra registro3) {
        int idUs = registro3.getIdUsuario();
        int idPr = registro3.getIdProducto();

        // Buscar Producto
        for (Producto prod: productos) {
            if (prod.getId() == idPr) {
                registro3.setProducto(prod);
                break;
            }
        }

        // Buscar Usuario
        for (Usuario us: usuarios) {
            if (us.getId() == idUs) {
                registro3.setUsuario(us);
                us.getCompras().add(registro3);
                break;
            }
        }
    }


    public void imprimirReporte() {
        elaborarLinea(150,'=');
        System.out.printf("%96s%n", "REPORTE DE USUARIOS - COMPRAS WEB DEL DIA");
        elaborarLinea(150,'=');
        System.out.printf("%-12s %-35s %-10s %-22s %-10s\n", "ID", "Nombre Completo", "DNI", "Telefono", "Email");
        elaborarLinea(150,'-');

        double totalFinal = 0;
        for (Usuario user : usuarios) {
            double totalUser = 0;
            user.imprimir();
            System.out.println();
            for (Compra com: user.getCompras()) totalUser += com.calcularPrecioFinal();
            totalFinal += totalUser;
        }

        elaborarLinea(150,'=');
        System.out.printf("TOTAL DEL DIA:  %.2f  (Compras Registradas: %d)\n", totalFinal, compras.size());
        elaborarLinea(150,'=');
    }

    public void elaborarLinea(int max, char c) {
        for (int i = 0; i < max; i++) {
            System.out.print(c);
        }
        System.out.println();
    }

}
