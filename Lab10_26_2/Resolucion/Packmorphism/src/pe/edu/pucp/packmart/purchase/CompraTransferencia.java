package pe.edu.pucp.packmart.purchase;

import java.util.Scanner;

public class CompraTransferencia extends Compra {
    @Override
    public String getTipo() {
        return "TRANSFERENCIA";
    }

    @Override
    public String getDescripcionAjuste() {
        return "Recargo 3%";
    }

    @Override
    public double calcularPrecioFinal() {
        return super.calcularSubtotal() * 1.03;
    }


}
