public class MainParentesis {
    public static void main(String[] args) {
        // Caso 1: (())
        PilaChar pila1 = new PilaChar();
        String texto1 = "(())";

        for (int i = 0; i < texto1.length(); i++) {
            char letra = texto1.charAt(i);
            if (letra == '(') {
                pila1.push(letra);
            } else if (letra == ')') {
                pila1.pop();
            }
        }
        System.out.println(texto1 + " balanceado: " + pila1.isEmpty());

        // Caso 2: (()
        PilaChar pila2 = new PilaChar();
        String texto2 = "(()";

        for (int i = 0; i < texto2.length(); i++) {
            char letra = texto2.charAt(i);
            if (letra == '(') {
                pila2.push(letra);
            } else if (letra == ')') {
                pila2.pop();
            }
        }
        System.out.println(texto2 + " balanceado: " + pila2.isEmpty());
    }
}