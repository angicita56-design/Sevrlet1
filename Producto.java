package Dominio;

public class Producto {
    private int id_producto;
    private String nombre;
    private double peso_kg;
    private String tipo;

    public Producto(int id_producto, String nombre, double peso_kg, String tipo) {
        this.id_producto = id_producto;
        this.nombre = nombre;
        this.peso_kg = peso_kg;
        this.tipo = tipo;
    }

    public Producto(int id_producto) {
        this.id_producto = id_producto;
    }

    public int getId_producto() {
        return id_producto;
    }

    public void setId_producto(int id_producto) {
        this.id_producto = id_producto;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double getPeso_kg() {
        return peso_kg;
    }

    public void setPeso_kg(double peso_kg) {
        this.peso_kg = peso_kg;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }
}
