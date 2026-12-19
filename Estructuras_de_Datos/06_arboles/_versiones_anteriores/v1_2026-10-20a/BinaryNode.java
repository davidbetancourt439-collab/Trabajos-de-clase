package node;

import javax.swing.tree.TreeNode;

public final class BinaryNode<T> extends TreeNode<T> {

    // Referencias a los hijos (pueden ser null).
    // private -> encapsulamiento estricto.
    private BinaryNode<T> left;
    private BinaryNode<T> right;

    public BinaryNode(T value) { 
        super(value); 
    }

    // GETTERS públicos -> lectura abierta.
    public BinaryNode<T> getLeft() { return left; }
    public BinaryNode<T> getRight() { return right; }

    // SETTERS package-private -> SOLO clases del mismo paquete pueden modificar los hijos.
    void setLeft(BinaryNode<T> n) { this.left = n; }
    void setRight(BinaryNode<T> n) { this.right = n; }

    public boolean isLeaf() {
        return left == null && right == null;
    }

    public int childCount() {
        int c = 0;
        if (left != null) c++;
        if (right != null) c++;
        return c;
    }
}
