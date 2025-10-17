// Creador concreto: crea objetos Impresion
public class CreadorImpresion extends CreadorProducto {
    private String color;

    public CreadorImpresion(String color) {
        this.color = color;
    }

    @Override
    public Producto crearProducto(int numero) {
        return new Impresion(numero, color);
    }
}

