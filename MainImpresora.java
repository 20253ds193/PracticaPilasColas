public class MainImpresora {
    public static void main(String[] args) {
        Cola impresora = new Cola();

        impresora.enqueue("11");
        impresora.enqueue("12");
        impresora.enqueue("13");

        System.out.println("Sale: " + impresora.dequeue());
        System.out.println("Sale: " + impresora.dequeue());

        System.out.println("Sigue el: " + impresora.getFirst());
    }
}