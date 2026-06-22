package ec.edu.unl.cc;

import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Named;
import java.io.Serializable;

@Named("productoBean")
@RequestScoped
public class ProductoBean implements Serializable {

    private String nombre;
    private Integer stock;
    private Double precio;
    private String mensaje;

    public void registrar() {
        mensaje = "Producto registrado correctamente:\n"
                + "Nombre: " + nombre + "\n"
                + "Stock: " + stock + "\n"
                + "Precio: $" + precio;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Integer getStock() {
        return stock;
    }

    public void setStock(Integer stock) {
        this.stock = stock;
    }

    public Double getPrecio() {
        return precio;
    }

    public void setPrecio(Double precio) {
        this.precio = precio;
    }

    public String getMensaje() {
        return mensaje;
    }

    public void setMensaje(String mensaje) {
        this.mensaje = mensaje;
    }
}
