public class Cola {

    String[] datos = new String[5];
    int inicio;
    int fin;

    public Cola() {
        this.inicio = 0;
        this.fin = -1;
    }

    public void enqueue(String dato) {
        if (fin == 4) {
            System.out.println("El rechasado es " + dato);
            return;
        }
        fin += 1;
        datos[fin] = dato;
    }

    public String peek() {
        return datos[fin];
    }

    public String getFirst() {
        return datos[inicio];
    }

    public String dequeue() {
        String valor = datos[inicio];
        inicio += 1;
        return valor;
    }

    public boolean isEmpty() {
        return inicio > fin;
    }

    public boolean isFull() {
        return fin == 4;
    }
}