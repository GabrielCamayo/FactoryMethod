import java.util.List;
import java.util.ArrayList;

// Producto concreto: Impresion
public class Impresion extends Producto {
    private String color;
    private List<Foto> fotos;

    public Impresion(int numero, String color) {
        this.numero = numero;
        this.color = color;
        this.fotos = new ArrayList<>();
    }

    public void agregarFoto(Foto foto) {
        fotos.add(foto);
    }

    @Override
    public void mostrarInfo() {
        System.out.println("Impresión #" + numero + " en color " + color);
        for (Foto f : fotos) {
            f.print();
        }
    }
}
