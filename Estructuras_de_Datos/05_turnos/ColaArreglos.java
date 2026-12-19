package TAREAs;



public class ColaArreglos<T> {
    private Object[] elementos;
    private int frente;
    private int tamaño;
    private int fin;
    private int capacidad;

    // Constructor con capacidad definida
    public ColaArreglos(int capacidad) {
        if (capacidad <= 0) {
            throw new IllegalArgumentException("capacidad debe ser mayor a 0"); //[span_2](start_span)[span_2](end_span)
        }
        this.capacidad = capacidad;
        this.elementos = new Object[capacidad];
        this.frente = 0;
        this.fin = -1;
        this.tamaño = 0;
    }

    // Constructor por defecto (necesario porque Turnos.java lo instancia sin argumentos)
    public ColaArreglos() {
        this(100); 
    }

    public void enqueue(T elemento) {
        if (isFull()) {
            throw new RuntimeException("cola llena (overFlow)"); //[span_3](start_span)[span_3](end_span)
        }
        fin = (fin + 1) % capacidad;
        elementos[fin] = elemento;
        tamaño++;
    }

    @SuppressWarnings("unchecked")
    public T dequeue() {
        if (isEmpty()) {
            throw new RuntimeException("cola vacia (underflow)"); //[span_4](start_span)[span_4](end_span)
        }
        T dato = (T) elementos[frente];
        elementos[frente] = null; 
        frente = (frente + 1) % capacidad;
        tamaño--;
        return dato;
    }

    public T peek() {
        if (isEmpty()) {
            throw new IllegalStateException("cola vacia"); //[span_5](start_span)[span_5](end_span)
        }
        return (T) elementos[frente];
    }

    public boolean isEmpty() {
        return tamaño == 0;
    }

    public boolean isFull() {
        return tamaño == capacidad;
    }

    public int size() {
        return tamaño;
    }

    @Override
    public String toString() {
        if (isEmpty()) {
            return "[]";
        }
        StringBuilder sb = new StringBuilder("[");
        int actual = frente;
        for (int i = 0; i < tamaño; i++) {
            sb.append(elementos[actual]);
            if (i < tamaño - 1) {
                sb.append(", ");
            }
            actual = (actual + 1) % capacidad;
        }
        sb.append("]");
        return sb.toString();
    }
}