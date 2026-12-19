import java.util.Scanner;

class Nodo {
    int valor;
    Nodo izquierdo;
    Nodo derecho;

    public Nodo(int valor) {
        this.valor = valor;
        this.izquierdo = null;
        this.derecho = null;
    }
}

public class preorder2 {
    private Nodo raiz;

    public preorder2() {
        this.raiz = null;
    }
    public void insertar(int valor) {
        this.raiz = insertarRecursivo(this.raiz, valor);
    }


    private Nodo insertarRecursivo(Nodo actual, int valor) {
        
        if (actual == null) {
            return new Nodo(valor);
        }

        
        if (valor < actual.valor) {
            actual.izquierdo = insertarRecursivo(actual.izquierdo, valor);
        } 
   
        else if (valor > actual.valor) {
            actual.derecho = insertarRecursivo(actual.derecho, valor);
        }
      

        return actual;
    }

  
    public void mostrarOrdenado() {
        inorden(this.raiz);
        System.out.println();
    }

    private void inorden(Nodo nodo) {
        if (nodo != null) {
            inorden(nodo.izquierdo);
            System.out.print(nodo.valor + " ");
            inorden(nodo.derecho);
        }
    }

    public static void main(String[] args) {
        preorder2 arbol = new preorder2();
        Scanner teclado =new Scanner(System.in);
        int r;
        int dato = 0;
        int no;
        System.out.println("cuantos datos");
        r=teclado.nextInt();
        while(dato<r) {
     System.out.println("dame los datos");
     no=teclado.nextInt();
        arbol.insertar(no);
        
dato++;
        }
        System.out.print("Estado del árbol ordenado: ");
        arbol.mostrarOrdenado();

        System.out.println("actualizar");
        arbol.insertar(5);
       

        System.out.print("Estado actualizado: ");
        arbol.mostrarOrdenado();
    }
}
