// Producto concreto: Camara
public class Camara extends Producto {
    private String marca;
    private String modelo;

    public Camara(int numero, String marca, String modelo) {
        this.numero = numero;
        this.marca = marca;
        this.modelo = modelo;
    }

    @Override
    public void mostrarInfo() {
        System.out.println("Cámara #" + numero + " " + marca + " " + modelo);
    }
}
