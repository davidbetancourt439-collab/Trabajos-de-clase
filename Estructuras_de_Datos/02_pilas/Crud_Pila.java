package Universidad;

import java.util.Scanner;
import java.util.Stack;

public class Crud_Pila {
	public static void main(String Args[]){
		
    int op=0;	
//	System.out.println("------PILA STRING------");
   // Stack<String> Pilas= new Stack<>();// pila stripo string
	
//System.out.println("-------PILA ENTERA------");
   /// Stack<Integer> pila = new Stack<>();
    
 //pila tipo bolean
	//Stack<Boolean>pilab=new Stack<>();
	
//System.out.println("-------PILA FLOAT---------");
	//Stack<Float>pilafloat=new Stack<>();
	
	   Scanner teclado = new Scanner(System.in);
       int opcion = 0;
    
       // Datos iniciales
       System.out.println("que tipo de dato desea creear la pila?");
       System.out.println("2. string");
       System.out.println("3. int");
       System.out.println("4. boleaan");
       System.out.println("5.float");
       
      op=teclado.nextInt();
      teclado.nextLine(); 
      if(op==2) {
    	  Stack<String> pila= new Stack<>();
    	   while (opcion != 8) {
               System.out.println(" MENU CRUD ");
               System.out.println("1. Crear");
               System.out.println("2. Leer");
               System.out.println("3. Actualizar");
               System.out.println("4. Eliminar");
               
               System.out.print("Opcion: ");
               if (teclado.hasNextInt()) {
                   opcion = teclado.nextInt();
                   teclado.nextLine(); 
               } else {
                   System.out.println("Por favor ingresa un número válido.");
                   teclado.nextLine();
                   continue;
               }

               switch (opcion) {
                   case 1:
                	    System.out.print("AGREGAR ");
            	        String nuevoElemento = teclado.nextLine();
            	        pila.push(nuevoElemento);
            	        System.out.println("Guardado correctamente.");
                       
                       
                       break;
                   case 2:
                       System.out.println("Leer"+pila); 
                      
                       break;
                   case 3:
                	   System.out.print("ACTUALIZAR  ");
                       int idx = teclado.nextInt();
                       teclado.nextLine();
                       if (idx >= 0 && idx < pila.size()) {
                           System.out.print("Nuevo nombre  indice; ");
                           String nuevoNombre = teclado.nextLine();
                           pila.set(idx, nuevoNombre);
                           System.out.println("Actualizado correctamente.");
                       } else {
                           System.out.println("Índice fuera de rango.");
                       }
                       
                       break;
                   case 4:
                	   System.out.print("ELIMINAR ");
                	   System.out.println("Eliminado: " + pila.pop());
                       
                       
                       break;
                 
                   default:
                       System.out.println("Opcion invalida.");
               }
           }
           teclado.close();
       }

      
      if(op==3) {
    	  Stack<Integer> pila = new Stack<>();
    	   while (opcion != 8) {
               System.out.println(" MENU CRUD ");
               System.out.println("1. Crear");
               System.out.println("2. Leer");
               System.out.println("3. Actualizar");
               System.out.println("4. Eliminar");
               
               System.out.print("Opcion: ");
               if (teclado.hasNextInt()) {
                   opcion = teclado.nextInt();
                   teclado.nextLine(); 
               } else {
                   System.out.println("Por favor ingresa un número válido.");
                   teclado.nextLine();
                   continue;
               }

               switch (opcion) {
                   case 1:
                	    System.out.print("AGREGAR ");
            	        int nuevoElemento = teclado.nextInt();
            	        pila.push(nuevoElemento);
            	        System.out.println("Guardado correctamente.");
                       
                       
                       break;
                   case 2:
                       System.out.println("Leer"+pila); 
                      
                       break;
                   case 3:
                	   System.out.print("ACTUALIZAR  ");
                       int idx = teclado.nextInt();
                       teclado.nextLine();
                       if (idx >= 0 && idx < pila.size()) {
                           System.out.print("Nuevo nombre  indice; ");
                           int nuevoNombre = teclado.nextInt();
                           pila.set(idx, nuevoNombre);
                           System.out.println("Actualizado correctamente.");
                       } else {
                           System.out.println("Índice fuera de rango.");
                       }
                       
                       break;
                   case 4:
                	   System.out.print("ELIMINAR ");
                	   System.out.println("Eliminado: " + pila.pop());
                       
                       
                       break;
                 
                   default:
                       System.out.println("Opcion invalida.");
               }
           }
           teclado.close();
       }
      
      if(op==4) {
    	  Stack<Boolean>pila=new Stack<>();
    	   while (opcion != 8) {
               System.out.println(" MENU CRUD ");
               System.out.println("1. Crear");
               System.out.println("2. Leer");
               System.out.println("3. Actualizar");
               System.out.println("4. Eliminar");
               
               System.out.print("Opcion: ");
               if (teclado.hasNextInt()) {
                   opcion = teclado.nextInt();
                   teclado.nextLine(); 
               } else {
                   System.out.println("Por favor ingresa un número válido.");
                   teclado.nextLine();
                   continue;
               }

               switch (opcion) {
                   case 1:
                	    System.out.print("AGREGAR ");
            	        Boolean nuevoElemento = teclado.nextBoolean();
            	        pila.push(nuevoElemento);
            	        System.out.println("Guardado correctamente.");
                       
                       
                       break;
                   case 2:
                       System.out.println("Leer"+pila); 
                      
                       break;
                   case 3:
                	   System.out.print("ACTUALIZAR  ");
                       int idx = teclado.nextInt();
                       teclado.nextLine();
                       if (idx >= 0 && idx < pila.size()) {
                           System.out.print("Nuevo nombre  indice; ");
                           Boolean nuevoNombre = teclado.nextBoolean();
                           pila.set(idx, nuevoNombre);
                           System.out.println("Actualizado correctamente.");
                       } else {
                           System.out.println("Índice fuera de rango.");
                       }
                       
                       break;
                   case 4:
                	   System.out.print("ELIMINAR ");
                	   System.out.println("Eliminado: " + pila.pop());
                       
                       
                       break;
                 
                   default:
                       System.out.println("Opcion invalida.");
               }
           }
           teclado.close();
       }
      
      if(op==5) {
    	  Stack<Float>pila=new Stack<>();
    	   while (opcion != 8) {
               System.out.println(" MENU CRUD ");
               System.out.println("1. Crear");
               System.out.println("2. Leer");
               System.out.println("3. Actualizar");
               System.out.println("4. Eliminar");
               
               System.out.print("Opcion: ");
               if (teclado.hasNextInt()) {
                   opcion = teclado.nextInt();
                   teclado.nextLine(); 
               } else {
                   System.out.println("Por favor ingresa un número válido.");
                   teclado.nextLine();
                   continue;
               }

               switch (opcion) {
                   case 1:
                	    System.out.print("AGREGAR ");
            	        float nuevoElemento = teclado.nextFloat();
            	        pila.push(nuevoElemento);
            	        System.out.println("Guardado correctamente.");
                       
                       
                       break;
                   case 2:
                       System.out.println("Leer"+pila); 
                      
                       break;
                   case 3:
                	   System.out.print("ACTUALIZAR  ");
                       float idx = teclado.nextFloat();
                       teclado.nextFloat();
                       if (idx >= 0 && idx < pila.size()) {
                           System.out.print("Nuevo nombre  indice; ");
                           float nuevoNombre = teclado.nextFloat();
                           pila.set((int) idx, nuevoNombre);
                           System.out.println("Actualizado correctamente.");
                       } else {
                           System.out.println("Índice fuera de rango.");
                       }
                       
                       break;
                   case 4:
                	   System.out.print("ELIMINAR ");
                	   System.out.println("Eliminado: " + pila.pop());
                       
                       
                       break;
                 
                   default:
                       System.out.println("Opcion invalida.");
               }
           }
           teclado.close();
       }
    	  
      
      else {
    	  System.out.println("opcion no valida");
      }
    

}
}
