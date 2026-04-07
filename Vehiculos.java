package Dominio;

public class Vehiculos {
        private int id_vehiculo;
        private String placa;
        private String modelo;
        private double capacidad_kg;
        private String estado;

    public Vehiculos(int id_vehiculo, String placa, String modelo, double capacidad_kg, String estado) {
        this.id_vehiculo = id_vehiculo;
        this.placa = placa;
        this.modelo = modelo;
        this.capacidad_kg = capacidad_kg;
        this.estado = estado;
    }

    public Vehiculos(int id_vehiculo) {
        this.id_vehiculo = id_vehiculo;
    }

    public int getId_vehiculo() {
        return id_vehiculo;
    }

    public void setId_vehiculo(int id_vehiculo) {
        this.id_vehiculo = id_vehiculo;
    }

    public String getPlaca() {
        return placa;
    }

    public void setPlaca(String placa) {
        this.placa = placa;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public double getCapacidad_kg() {
        return capacidad_kg;
    }

    public void setCapacidad_kg(double capacidad_kg) {
        this.capacidad_kg = capacidad_kg;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }
}
