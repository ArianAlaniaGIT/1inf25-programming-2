package pe.edu.pucp.atu.capture;

import pe.edu.pucp.atu.lane.*;
import pe.edu.pucp.atu.register.Registro;

import java.util.Scanner;

public class Captura extends Registro {
    private String placa;
    private double velocidad;
    private Carril carril;
    private double latitud;
    private double longitud;
    private String region;
    private String provincia;
    private int km;
    private String fecha;
    private String hora;
    private String codigoCamara;

    public Captura() {
        this.placa = "";
        this.velocidad = 0;
        this.carril = null;
        this.latitud = 0;
        this.longitud = 0;
        this.region = "";
        this.provincia = "";
        this.km = 0;
        this.fecha = "";
        this.hora = "";
        this.codigoCamara = "";
    }

    public String getPlaca() {
        return placa;
    }

    public void setPlaca(String placa) {
        this.placa = placa;
    }

    public double getVelocidad() {
        return velocidad;
    }

    public void setVelocidad(double velocidad) {
        this.velocidad = velocidad;
    }

    public Carril getCarril() {
        return carril;
    }

    public void setCarril(Carril carril) {
        this.carril = carril;
    }

    public double getLatitud() {
        return latitud;
    }

    public void setLatitud(double latitud) {
        this.latitud = latitud;
    }

    public double getLongitud() {
        return longitud;
    }

    public void setLongitud(double longitud) {
        this.longitud = longitud;
    }

    public String getRegion() {
        return region;
    }

    public void setRegion(String region) {
        this.region = region;
    }

    public String getProvincia() {
        return provincia;
    }

    public void setProvincia(String provincia) {
        this.provincia = provincia;
    }

    public int getKm() {
        return km;
    }

    public void setKm(int km) {
        this.km = km;
    }

    public String getFecha() {
        return fecha;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    public String getHora() {
        return hora;
    }

    public void setHora(String hora) {
        this.hora = hora;
    }

    public String getCodigoCamara() {
        return codigoCamara;
    }

    public void setCodigoCamara(String codigoCamara) {
        this.codigoCamara = codigoCamara;
    }

    @Override
    public void cargar(Scanner archivo) {
        placa = archivo.next();
        velocidad = archivo.nextDouble();
        int numCarril = archivo.nextInt();
        if (numCarril == 1) {
            carril = new CarrilEmergencia();
        } else if (numCarril == 2) {
            carril = new CarrilLento();
        } else if (numCarril == 3 || numCarril == 4) {
            carril = new CarrilEstandar();
        } else if (numCarril == 5) {
            carril = new CarrilRapido();
        }

        latitud = archivo.nextDouble();
        longitud = archivo.nextDouble();
        region = archivo.next();
        provincia = archivo.next();
        km = archivo.nextInt();
        fecha = archivo.next();
        hora = archivo.next();
        codigoCamara = archivo.next();
    }

    @Override
    public void imprimir() {
        System.out.println("Placa: " + placa);
        System.out.println("Velocidad: " + velocidad + " km/h");
        System.out.println("Ubicación: Lat " + latitud + ", Lon " + longitud);
        System.out.println("Región: " + region);
        System.out.println("Provincia: " + provincia);
        System.out.println("Kilómetro: " + km);
        System.out.println("Fecha: " + fecha);
        System.out.println("Hora: " + hora);
        System.out.println("Código Cámara: " + codigoCamara);
    }
}
