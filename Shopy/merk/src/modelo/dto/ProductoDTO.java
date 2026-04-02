package modelo.dto;

public class ProductoDTO {

    private String nombre;
    private String marca;
    private String modelo;
    private String voltaje;
    private double precio;

    public ProductoDTO() {
    }

    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getMarca() {
        return marca;
    }
    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getModelo() {
        return modelo;
    }
    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public String getVoltaje() {
        return voltaje;
    }
    public void setVoltaje(String voltaje) {
        this.voltaje = voltaje;
    }

    public double getPrecio() {
        return precio;
    }
    public void setPrecio(double precio) {
        this.precio = precio;
    }
}