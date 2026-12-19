package Tareas;

import java.util.Stack;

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

public class preorder {

    // Método recursivo para el recorrido Preorden (N-I-D)
    public static void preordenRecursivo(Nodo nodo) {
        // Caso base: nodo vacío
        if (nodo == null) {
            return;
        }

        // 1. Visitar el nodo actual
        System.out.print(nodo.valor + " ");

        // 2. Recorrer el subárbol izquierdo
        preordenRecursivo(nodo.izquierdo);

        // 3. Recorrer el subárbol derecho
        preordenRecursivo(nodo.derecho);
    }

    public static void main(String[] args) {
        /*
         * Estructura del árbol:
         *        1
         *       / \
         *      2   3
         *          / \
         *         4   5
         */         
    	 //
           
        Nodo raiz = new Nodo(10);
        raiz.izquierdo = new Nodo(20);
        raiz.derecho = new Nodo(30);
        raiz.derecho.izquierdo = new Nodo(80);
        raiz.derecho.izquierdo.izquierdo=new Nodo(50);
        raiz.derecho.derecho = new Nodo(100);
        raiz.derecho.derecho.izquierdo=new Nodo(40);
        raiz.derecho.derecho.derecho=new Nodo(70);
        raiz.derecho.derecho.derecho.izquierdo=new Nodo(60);
        raiz.derecho.derecho.derecho.derecho=new Nodo(90);

        System.out.print("Preorden Recursivo: ");
        preordenRecursivo(raiz);
    }
}
