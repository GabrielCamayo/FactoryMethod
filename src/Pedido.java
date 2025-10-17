import java.util.ArrayList;
import java.util.Date;
import java.util.List;

// Clase Pedido: cliente del patrón Factory Method
public class Pedido {
    private Cliente cliente;
    private List<Producto> productos;
    private Date fecha;
    private int numeroTarjetaCredito;

    public Pedido(Cliente cliente, int tarjetaCredito) {
        this.cliente = cliente;
        this.numeroTarjetaCredito = tarjetaCredito;
        this.fecha = new Date();
        this.productos = new ArrayList<>();
    }

    // Método que utiliza el Factory Method para agregar productos
    public void agregarProducto(CreadorProducto creador, int numero) {
        Producto nuevo = creador.crearProducto(numero);
        productos.add(nuevo);
    }

    // Muestra los detalles del pedido y los productos incluidos
    public void mostrarPedido() {
        System.out.println("Pedido de " + cliente.getNombre() + " el " + fecha);
        for (Producto p : productos) {
            p.mostrarInfo();
        }
    }
}
