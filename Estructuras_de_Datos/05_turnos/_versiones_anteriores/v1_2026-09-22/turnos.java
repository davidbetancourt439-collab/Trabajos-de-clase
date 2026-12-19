package ale;

import java.util.Scanner;

import javax.swing.JOptionPane;

import List.ColaArreglo;

public class turnos {

	public static void main(String[] args) {
		 System.out.println("=".repeat(60));
	        System.out.println("DEMOSTRACIÓN DE COLA CIRCULAR");
	        System.out.println("=".repeat(60));
	        
	        Scanner teclado=new Scanner(System.in);
	        int n=0;
	        ColaArreglo<Integer> cola = new ColaArreglo<>(5);
	        ColaArreglo<Integer> colaB = new ColaArreglo<>(5);
	        ColaArreglo<Integer> colaC = new ColaArreglo<>(5);
	        ColaArreglo<Integer> colaA = new ColaArreglo<>(5);
	       
	        	
	        System.out.println("menu");
	        System.out.println("1.solicitar turnos");
	        System.out.println("2.");
	        System.out.println("3.");
	        System.out.println("4.");
	        System.out.println("opcion: ");
	       n = teclado.nextInt();
	      while(n!=5) {
	       switch(n) {
	       case 1:
	    	   
		        int nuevoturno=0;
		        int solicitar_turno=JOptionPane.showConfirmDialog(null, 
		        		"quieres solicitar un turno?",
		        		"selecione una opcion",
		        		JOptionPane.YES_NO_OPTION);
		        int Cita_prev=JOptionPane.showConfirmDialog(null, 
		        		"tiene cita previa?",
		        		"selecione una opcion",
		        		JOptionPane.YES_NO_OPTION);
		        int prioridad=JOptionPane.showConfirmDialog(null, 
		        		"es mujer embarazada,adulto mayor,o discapacitado?",
		        		"selecione una opcion",
		        		JOptionPane.YES_NO_OPTION);
		       
			 
		       
				if(solicitar_turno==JOptionPane.YES_OPTION&&Cita_prev==JOptionPane.YES_OPTION&&prioridad==JOptionPane.YES_OPTION){
					nuevoturno=nuevoturno+1;
				
					 colaA.enqueue(nuevoturno);
					 System.out.println("turno: AAA"+nuevoturno);
				}
					 else {
				if(solicitar_turno==JOptionPane.YES_OPTION&&Cita_prev==JOptionPane.YES_OPTION){
					nuevoturno=nuevoturno+1;
				
					 colaB.enqueue(nuevoturno);
					 System.out.println("turno: AAb"+nuevoturno);
				
		            
				}	 
					 else {
				if(solicitar_turno==JOptionPane.YES_OPTION){
					nuevoturno=nuevoturno+1;
				
					 colaC.enqueue(nuevoturno);
					 System.out.println("turno: ABC"+nuevoturno);
				
		            }
					 }
				}
					 
		        System.out.println("TURNOS");
		        System.out.println("contenido: " + colaA+" "+colaB+"  "+colaC); // [10, 20, 30, 40, 50]
		        System.out.println("llena: " + cola.isFull()); // Fixed: Added ()
	    	   
	       break;
	       }
	        }
	       
	        // 3. Probar overflow
	        try {
	            cola.enqueue(70);
	        } catch(IllegalStateException e) { // Fixed: Properly enclosed try block before catch
	            System.out.println("Overflow detectado: " + e.getMessage());
	        }
	        
	        // 4. Desencolar algunos
	        System.out.println("\nDequeue: " + cola.dequeue()); // 10
	        System.out.println("Dequeue: " + cola.dequeue()); // 20
	        System.out.println("Dequeue: " + cola.dequeue()); // 30
	        System.out.println("contenido: " + cola); // [40, 50]
	        
	        // 5. Encolar 60 y 70 (Prueba de circularidad)
	        cola.enqueue(60); // Fixed: Typo 'equeue'
	        cola.enqueue(70);
	        System.out.println("\nDespués de encolar 60 y 70 (circularidad):");
	        System.out.println("contenido: " + cola); // [40, 50, 60, 70]
	        System.out.println("tamaño: " + cola.size());
	        
	        // 6. Peek
	        System.out.println("peek: " + cola.peek()); // Fixed: String concatenation
	        
	        // 7. Vaciar
	        System.out.println("\nVaciando:");
	        while(!cola.isEmpty()) {
	            System.out.print(cola.dequeue() + " "); // 40 50 60 70
	        }
	        System.out.println("\nvacía: " + cola.isEmpty()); // true
	        
	        // 8. Probar underflow
	        try {
	            cola.dequeue();
	        } catch(IllegalStateException e) { // Fixed: Properly enclosed try block
	            System.out.println("Underflow detectado: " + e.getMessage());
	        }
	    }

	}


