package pe.edu.pucp.packmart.purchase;

import java.util.Scanner;

public class CompraEfectivo extends Compra {


    @Override
    public String getTipo() {
        return "EFECTIVO";
    }

    @Override
    public String getDescripcionAjuste() {
        return "Sin ajuste";
    }

    @Override
    public double calcularPrecioFinal() {
        return super.calcularSubtotal();
    }


}
