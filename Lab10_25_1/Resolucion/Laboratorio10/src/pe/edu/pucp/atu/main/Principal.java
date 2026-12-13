package pe.edu.pucp.atu.main;

import pe.edu.pucp.atu.authority.AutoridadTransporte;


import java.io.IOException;

public class Principal {
    public static void main(String[] args) throws IOException {
        AutoridadTransporte atu = new AutoridadTransporte("datos.txt");
        atu.cargarDatos();
        atu.procesarCapturas();
        atu.imprimirInfracciones();
    }
}
