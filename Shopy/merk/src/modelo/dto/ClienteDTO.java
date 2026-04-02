package modelo.dto;

public class ClienteDTO {

    private String nombre;
    private String telefono;
    private String tipoAfiliacion;

    public ClienteDTO() {
    }

    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getTelefono() {
        return telefono;
    }
    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getTipoAfiliacion() {
        return tipoAfiliacion;
    }
    public void setTipoAfiliacion(String tipoAfiliacion) {
        this.tipoAfiliacion = tipoAfiliacion;
    }
}