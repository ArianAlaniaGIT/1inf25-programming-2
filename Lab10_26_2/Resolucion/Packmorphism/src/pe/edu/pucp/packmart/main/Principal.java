package pe.edu.pucp.packmart.main;

import pe.edu.pucp.packmart.mainPlatform.PlataformaWeb;

import java.io.FileNotFoundException;

public class Principal {

    public static void main(String[] args) throws FileNotFoundException {

        PlataformaWeb plataforma = new PlataformaWeb("datos.txt");
        plataforma.cargarDatos();
        plataforma.imprimirReporte();

    }
}
