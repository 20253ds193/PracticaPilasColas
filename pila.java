public class pila {
    int tope;
    int[] datos;

    public pila() {
        tope = -1;
        datos = new int[5];
    }

    public void push(int dato) {
        if (tope == 4) {
            System.out.println("No no no, ya se lleno");
            return;
        }
        this.tope += 1;
        this.datos[tope] = dato;
    }

    public int peek() {
        return datos[tope];
    }

    public int pop() {
        int valor = datos[tope];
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