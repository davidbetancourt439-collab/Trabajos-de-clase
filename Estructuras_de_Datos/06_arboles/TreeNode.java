/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */


/**
 *
 * @author salacity512
 */
package node;

import java.util.Objects;

/**
 * Base ABSTRACTA compartida por todos los nodos.
 *
 * HERENCIA: BinaryNode y NaryNode heredan de aquí.
 * ENCAPSULAMIENTO: 'value' es final -> inmutable.
 * protected -> accesible a subclases, no al mundo exterior.
 */
public abstract class TreeNode<T> implements Node<T> {

    // final -> no se puede reasignar después del constructor.
    // protected -> accesible a subclases, oculto al cliente.
    protected final T value;

    protected TreeNode(T value) {
        // Objects.requireNonNull falla rápido si value == null.
        // Esto evita bugs silenciosos más adelante.
        this.value = Objects.requireNonNull(
            value,
            "El valor del nodo no puede ser null"
        );
    }

    @Override
    public T getValue() { return value; }

    @Override
    public String toString() { return String.valueOf(value); }
}
