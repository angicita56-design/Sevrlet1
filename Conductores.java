package Dominio;

public class Conductores {
        private int id_conductor;
        private String nombre;
        private String licencia;
        private String telefono;
        private String estado;

    public Conductores(int id_conductor, String nombre, String licencia, String telefono, String estado) {
        this.id_conductor = id_conductor;
        this.nombre = nombre;
        this.licencia = licencia;
        this.telefono = telefono;
        this.estado = estado;
    }

    public Conductores(int id_conductor) {
        this.id_conductor = id_conductor;
    }

    public int getId_conductor() {
        return id_conductor;
    }

    public void setId_conductor(int id_conductor) {
        this.id_conductor = id_conductor;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getLicencia() {
        return licencia;
    }

    public void setLicencia(String licencia) {
        this.licencia = licencia;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }
}

