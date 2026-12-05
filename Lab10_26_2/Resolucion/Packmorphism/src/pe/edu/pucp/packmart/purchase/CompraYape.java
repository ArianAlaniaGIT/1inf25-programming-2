package pe.edu.pucp.packmart.purchase;

import java.util.Scanner;

public class CompraYape extends Compra {
    @Override
    public String getTipo() {
        return "YAPE";
    }

    @Override
    public String getDescripcionAjuste() {
        return "Dscto 5%";
    }

    @Override
    public double calcularPrecioFinal() {
        return super.calcularSubtotal() * 0.95;
    }


}
