public class MainInvertir {
    public static void main(String[] args) {
        PilaChar pila = new PilaChar();

        pila.push('J');
        pila.push('A');
        pila.push('V');
        pila.push('A');

        String palabra = "";
        while (!pila.isEmpty()) {
            palabra = palabra + pila.pop();
        }

        System.out.println(palabra);
    }
}