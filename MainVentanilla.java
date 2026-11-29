public class MainVentanilla {
    public static void main(String[] args) {
        Cola turnos = new Cola();

        turnos.enqueue("101");
        turnos.enqueue("102");
        turnos.enqueue("103");

        System.out.println("Se atendio el " + turnos.dequeue());

        turnos.enqueue("104");

        System.out.println("Sigue el " + turnos.getFirst());
        System.out.println("El ultimo formado es el " + turnos.peek());
    }
}