package node;

public class Main {

    public static void main(String[] args) {
        BinaryNode<Integer> root = new BinaryNode<>(50);   
        BinaryNode<Integer> n30 = new BinaryNode<>(30);   
        BinaryNode<Integer> n70 = new BinaryNode<>(70); 
        BinaryNode<Integer> n20 = new BinaryNode<>(20); 
        BinaryNode<Integer> n40 = new BinaryNode<>(40); 
        BinaryNode<Integer> n60 = new BinaryNode<>(60); 
        BinaryNode<Integer> n80 = new BinaryNode<>(80); 

        // Conexión correcta de la estructura del árbol
        root.setLeft(n30);
        root.setRight(n70);

        n30.setLeft(n20);
        n30.setRight(n40);

        n70.setLeft(n60);
        n70.setRight(n80);

        // Llamada al método de impresión
        printTree(root, "", true);
    }

    static void printTree(BinaryNode<Integer> node, String prefix, boolean isLeft) {
        if (node == null) return;

        // Muestra el prefijo e indica con "L--" o "R--" si es hijo izquierdo o derecho
        System.out.println(prefix + (isLeft ? "├── " : "└── ") + node.getValue());

        // Llamadas recursivas para hijo izquierdo e hijo derecho
        printTree(node.getLeft(), prefix + (isLeft ? "│   " : "    "), true);
        printTree(node.getRight(), prefix + (isLeft ? "│   " : "    "), false);
    }
}