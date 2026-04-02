package modelo.dto;

public class VentaDTO {

    private ClienteDTO  cliente;
    private ProductoDTO producto;
    private int         cantidad;
    private double      porcentajeDescuento;
    private double      descuentoAplicado;
    private double      totalFinal;

    public VentaDTO() {
    }

    public ClienteDTO getCliente() {
        return cliente;
    }
    public void setCliente(ClienteDTO cliente) {
        this.cliente = cliente;
    }

    public ProductoDTO getProducto() {
        return producto;
    }
    public void setProducto(ProductoDTO producto) {
        this.producto = producto;
    }

    public int getCantidad() {
        return cantidad;
    }
    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public double getPorcentajeDescuento() {
        return porcentajeDescuento;
    }
    public void setPorcentajeDescuento(double porcentajeDescuento) {
        this.porcentajeDescuento = porcentajeDescuento;
    }

    public double getDescuentoAplicado() {
        return descuentoAplicado;
    }
    public void setDescuentoAplicado(double descuentoAplicado) {
        this.descuentoAplicado = descuentoAplicado;
    }

    public double getTotalFinal() {
        return totalFinal;
    }
    public void setTotalFinal(double totalFinal) {
        this.totalFinal = totalFinal;
    }
}