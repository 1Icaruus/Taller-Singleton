public class ImpresoraSingleton {

    public static void main(String[] args) {
        Impresora impresora1 = Impresora.getInstance();
        impresora1.imprimir("Documento de Juan");

        Impresora impresora2 = Impresora.getInstance();
        impresora2.imprimir("Documento de María");

        System.out.println("¿Es la misma impresora? " + (impresora1 == impresora2));
    }
}

class Impresora {

    private static Impresora instancia;

    private Impresora() {
        System.out.println("Impresora encendida (solo pasa una vez).");
    }

    public static Impresora getInstance() {
        if (instancia == null) {
            instancia = new Impresora();
        }
        return instancia;
    }

    public void imprimir(String documento) {
        System.out.println("Imprimiendo: " + documento);
    }
}
