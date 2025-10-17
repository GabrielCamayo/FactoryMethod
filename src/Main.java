public class Main {
    public static void main(String[] args) {
        // Crear un cliente
        Cliente cliente = new Cliente("987654", "Laura");
        Pedido pedido = new Pedido(cliente, 123456789);

        // Creadores concretos
        CreadorProducto creadorImpresion = new CreadorImpresion("RGB");
        CreadorProducto creadorCamara = new CreadorCamara("Canon", "EOS R5");

        // Crear una impresión con fotos
        Impresion impresion1 = (Impresion) creadorImpresion.crearProducto(10);
        impresion1.agregarFoto(new Foto("playa.jpg"));
        impresion1.agregarFoto(new Foto("montaña.png"));

        // Crear otra impresión sin fotos
        Impresion impresion2 = (Impresion) creadorImpresion.crearProducto(11);

        // Crear dos cámaras
        Camara camara1 = (Camara) creadorCamara.crearProducto(20);
        Camara camara2 = (Camara) creadorCamara.crearProducto(21);

        // Agregar productos al pedido
        pedido.agregarProducto(creadorImpresion, 12); // otra impresión
        pedido.agregarProducto(creadorCamara, 22);    // otra cámara

        // Mostrar productos individuales
        System.out.println("=== Productos individuales creados ===");
        impresion1.mostrarInfo();
        impresion2.mostrarInfo();
        camara1.mostrarInfo();
        camara2.mostrarInfo();

        // Mostrar el pedido completo
        System.out.println("\n=== Resumen del pedido ===");
        pedido.mostrarPedido();
    }
}


