public class MainNumeros {
    public static void main(String[] args) {
        pila pila = new pila();

        pila.push(1);
        pila.push(2);
        pila.push(3);
        pila.push(4);

        while (!pila.isEmpty()) {
            System.out.print(pila.pop() + " ");
        }
    }
}