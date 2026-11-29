public class MainNavegador {
    public static void main(String[] args) {
        PilaString historial = new PilaString();

        historial.push("Inicio");
        historial.push("Google");
        historial.push("YouTube");

        // Primer "atras"
        System.out.println("Sale: " + historial.pop());
        System.out.println("Queda en: " + historial.peek());

        // Segundo "atras"
        System.out.println("Sale: " + historial.pop());
        System.out.println("Queda en: " + historial.peek());
    }
}