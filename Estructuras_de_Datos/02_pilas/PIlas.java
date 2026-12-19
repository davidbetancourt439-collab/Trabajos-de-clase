package Universidad;

import java.util.Stack;

public class PIlas {
    public static void main(String[] args) {
        // Crear la pila de String
    	System.out.println("------PILA STRING------");
    
    	Stack<String> Pilas= new Stack<>();// pila stripo string
    	Pilas.push("10");
    	System.out.println("pila String"+Pilas);
    	
    	System.out.println("-------PILA ENTERA------");
       Stack<Integer> pila = new Stack<>();

        // Insertar elementos (push)
        pila.push(10);
        pila.push(20);
        pila.push(350);
        pila.push(20+10-50);
        // Ver el elemento superior sin eliminarlo (peek)
        System.out.println("Cima: " + pila.peek());
        System.out.println("Size " + pila.size());

        // Eliminar y obtener el elemento superior (pop)
        System.out.println("Eliminado: " + pila.pop()); // 

        // Comprobar si está vacía
        System.out.println("¿Está vacía? " + pila.isEmpty()); // 
        //mostrar pila completa 
        System.out.println("pila:"+pila);
        //search
        System.out.println("SEARCH " + pila.search(3));
        //size
        System.out.println("Size " + pila.size());
        
        System.out.println("------PILA BOOLEAN---------");
         
    	
    	//pila tipo bolean
    	Stack<Boolean>pilab=new Stack<>();
    	pilab.push(true);
    	pilab.push(false);
    	pilab.push(false);
    	System.out.println("pila boleaan"+pilab);
    	//pila tipo float
    	System.out.println("-------PILA FLOAT---------");
    	Stack<Float>pilafloat=new Stack<>();
    	pilafloat.push(2.2f);
    	pilafloat.push(2.3f);
    	pilafloat.push(2.44f);
    	System.out.println("pila float"+pilafloat);
    	
    }
}
