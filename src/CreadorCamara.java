// Creador concreto: crea objetos Camara
public class CreadorCamara extends CreadorProducto {
    private String marca;
    private String modelo;

    public CreadorCamara(String marca, String modelo) {
        this.marca = marca;
        this.modelo = modelo;
    }

    @Override
    public Producto crearProducto(int numero) {
        return new Camara(numero, marca, modelo);
    }
}
