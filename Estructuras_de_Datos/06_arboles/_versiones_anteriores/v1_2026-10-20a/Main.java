/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package node;
import java.util.LinkedList;
import java.util.Queue;
public class Main{
    public static void main(String[] args){
     BinaryNode<Integer> root = new BinaryNode<>(50);   
       BinaryNode<Integer> n30 = new BinaryNode<>(30);   
         BinaryNode<Integer> n70 = new BinaryNode<>(70); 
           BinaryNode<Integer> n20 = new BinaryNode<>(20); 
             BinaryNode<Integer> n40 = new BinaryNode<>(40); 
             BinaryNode<Integer> n60 = new BinaryNode<>(60); 
             BinaryNode<Integer> n80 = new BinaryNode<>(80); 
             root.setLeft(n30);
             n30.setRight(n70);
             n30.setLeft(n20);
             n30.setRight(n40);
             n30.setLeft(n60);
             n30.setRight(n80);
             PrintTree(root,"",true);
             static void printTree(BinaryNode<Integer>node,String prefix, boolean isLeft){
                 if (node==null)return ;
                 System.out.println(prefix +(isLeft ?"-":"-")+node.getValue());
                 printTree(node.getLeft(),
                         prefix+(isLeft?"|":"|"),
                         )
             }
    }
}
