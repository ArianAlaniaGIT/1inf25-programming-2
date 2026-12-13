package pe.edu.pucp.atu.authority;

import pe.edu.pucp.atu.capture.Captura;
import pe.edu.pucp.atu.infringement.RegistroInfraccion;
import pe.edu.pucp.atu.lane.Carril;
import pe.edu.pucp.atu.owner.Propietario;
import pe.edu.pucp.atu.register.Registro;
import pe.edu.pucp.atu.vehicle.Vehiculo;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class AutoridadTransporte {
    private final List<Propietario> propietarios;
    private final List<Vehiculo> vehiculos;
    private final List<Captura> capturas;
    private final List<RegistroInfraccion> regInfracciones;
    private Scanner archivo;

    public AutoridadTransporte(String nombArch) throws FileNotFoundException {
        this.propietarios = new ArrayList<>();
        this.vehiculos = new ArrayList<>();
        this.capturas = new ArrayList<>();
        this.regInfracciones = new ArrayList<>();
        this.archivo = new Scanner(new File(nombArch));
    }

    public void cargarDatos() {
        this.cargarPropietarios();
        this.cargarVehiculos();
        this.cargarCapturas();
    }

    public void cargarPropietarios() {


        while(true) {
            Registro registro1 = new Propietario();
            if (archivo.hasNext("FIN"))break;
            registro1.cargar(archivo);
            propietarios.add((Propietario) registro1);
        }
        String cadena = archivo.next();
    }

    public void cargarVehiculos() {

        while(true) {
            Registro registro2 = new Vehiculo();
            if (archivo.hasNext("FIN")) break;
            registro2.cargar(archivo);
            vehiculos.add((Vehiculo) registro2);
        }

        for (Vehiculo veh : vehiculos) {
            for (Propietario prop: propietarios) {
                if (veh.getPropietario().getDni() == prop.getDni()) {
                    veh.setPropietario(prop);
                    break;
                }
            }
        }
        String cadena = archivo.next();
    }



    public void cargarCapturas() {

        while(archivo.hasNext()) {
            Registro registro3 = new Captura();
            registro3.cargar(archivo);
            capturas.add((Captura) registro3);
        }
    }

    public void procesarCapturas() {
        for (Captura cap : capturas) {
            Carril carril = cap.getCarril();
            int km = cap.getKm();
            double vel = cap.getVelocidad();

            String cat = "";

            RegistroInfraccion registro = new RegistroInfraccion();
            registro.setCaptura(cap);

            for (Vehiculo veh : vehiculos) {
                if (cap.getPlaca().equals(veh.getPlaca())) {
                    cat = veh.getCategoria();
                    registro.setVehiculo(veh);
                    break;
                }
            }

            if (!carril.velocidadPermitida(km,vel)) {
                registro.setCodigoInfraccion("M20");
                registro.setMonto(963.00);
                registro.setPuntos(50);
            } else if (!carril.vehiculoPermitido(cat)) {
                registro.setCodigoInfraccion("G29");
                registro.setPuntos(50);
                registro.setMonto(428.00);
            }

            if (!registro.getCodigoInfraccion().isEmpty()) {
                regInfracciones.add(registro);
            }
        }
    }

    public void imprimirInfracciones() {

        elaborarLinea();
        for (RegistroInfraccion reg : regInfracciones) {
            System.out.println("REGISTRO DE INFRACCION DE TRANSITO");
            elaborarLinea();
            System.out.println("Código de Infracción: " + reg.getCodigoInfraccion());
            System.out.println("Monto de la Multa: S/." + reg.getMonto());
            System.out.println("Puntos en Licencia: " + reg.getPuntos());
            elaborarLinea();
            System.out.println("DESTINATARIO DE LA INFRACCIÓN: ");
            elaborarLinea();
            reg.getVehiculo().getPropietario().imprimir();
            elaborarLinea();
            System.out.println("DATOS DEL VEHÍCULO: ");
            elaborarLinea();
            reg.getVehiculo().imprimir();
            elaborarLinea();
            System.out.println("DATOS DE LA CAPTURA ELECTRÓNICA: ");
            reg.getCaptura().imprimir();
            elaborarLinea();
        }
    }

    public void elaborarLinea() {
        for (int i = 0; i < 50; i++) System.out.print("=");
        System.out.println();
    }
}
