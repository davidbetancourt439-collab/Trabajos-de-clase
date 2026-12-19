/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author salacity410
 */
public class ColaArreglos {
    private T[] elementos;
    private int frente;
    private int tamaño;
    private int fin;
    private int capacidad;
    //constructor
    @SuppressWarnings("unchecked");
    public colaarreglos(int capacidad){
        if(capacidad<=0)
            throw new IllegalArgumentException("capacidad debe mayor>0");
        this.capacidad=capacidad;
        this.elementos=(t[]) new Object[capacidad];//(cast valido)
        this.frente=0;
        this.fin=-1;//empieza en -1
        this.tamaño=0;
    }
    //enqueue
    public void enqueue(T elemento){
        if(tamaño==capacidad)
            throw new IllegalArgumentException("cola llena(overFlow)");
       fin=(fin+1)%capacidad;
       elementos[fin]=elementos;
       tamaño++;
        
    }
     public void dequeue(){
        if(isEmpty)
            throw new IllegalArgumentException("cola vacia(underflow)");
       T dato=elementos[frente];
       elementos[frente]=null;
       frente=(frente+1)%capacidad;
       tamaño--;
       return dato;
        
    }
     //peek
     public T peek(){
         if(isEmpty());
         throw new IllegalStateException("colavacia");
         
         
     }
     //utilidades
     public Boolean isEmpty(){return tamaño==0;}
      public Boolean isFull(){return tamaño==capacidad;}
       public int size(){return tamaño;}
       @Override
     public String toString(){
         if(isEmpty())return"[]";
         StringBuilder sb= new StringBuilder("[");
         for(int i=0;i<tamaño;i++){
             sb.append(elementos[(frente+i)%capacidad]);
             if(i<elemento-1)sb.append(",");
         }
         return sb.append("]").toString();
     }
}
