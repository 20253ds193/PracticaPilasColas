public class PilaChar {
    int tope;
    char[] datos;

    public PilaChar() {
        tope = -1;
        datos = new char[5];
    }

    public void push(char dato) {
        if (tope == 4) {
            System.out.println("No no no, ya se lleno");
            return;
        }
        this.tope += 1;
        this.datos[tope] = dato;
    }

    public char peek() {
        return datos[tope];
    }

    public char pop() {
        char valor = datos[tope];
        tope -= 1;
        return valor;
    }

    public boolean isEmpty() {
        return tope == -1;
    }

    public boolean isFull() {
        return tope == 4;
    }
}