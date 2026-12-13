package pe.edu.pucp.atu.lane;

public class CarrilEstandar extends Carril{
    @Override
    public String getTipo() {
        return "Estándar";
    }

    @Override
    public double velocidadMaxima(int km) {
        if (km <= 100) {
            return 80.00;
        } else if (km <= 200) {
            return 120.00;
        } else if (km <= 300) {
            return 100.00;
        }
        return 0;
    }

    @Override
    public boolean velocidadPermitida(int km, double velocidad) {
        return velocidad <= velocidadMaxima(km);
    }

    @Override
    public boolean vehiculoPermitido(String categoria) {
        return categoria.equals("Motocicleta") ||
                categoria.equals("Coupe") ||
                categoria.equals("SUV") ||
                categoria.equals("Camioneta") ||
                categoria.equals("Sedan") ||
                categoria.equals("Ambulancia");
    }
}
