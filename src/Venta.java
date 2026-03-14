import java.time.LocalDate;
import java.util.*;
public class Venta {
    private Cliente cliente;
    private Producto producto;
    private Vendedor vendedor;
    private LocalDate fecha;
    private String formaPago;
    private int cantidad;
    
    public Venta(Cliente cliente, Producto producto, Vendedor vendedor, LocalDate fecha, String formaPago, int cantidad){
        this.cliente = cliente;
        this.producto = producto;
        this.vendedor = vendedor;
        this.fecha = fecha;
        this.formaPago = formaPago;
        this.cantidad = cantidad;
        
    }

    public LocalDate getFecha(){
        return fecha;
    }

    public String getFormaPago(){
        return formaPago;
    }

    public Cliente getCliente(){return cliente;}

    public Producto getProducto(){return producto;}

    public int getCantidad() {return cantidad;
    }

    public double calcularTotal(){
        return producto.getPrecio() * cantidad;
    }


}
