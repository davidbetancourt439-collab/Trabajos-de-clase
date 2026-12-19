/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package etd;

import java.util.Scanner;
import java.util.Stack;

public class ETd {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
          Scanner teclado = new Scanner(System.in);
        Stack<String> Historialc= new Stack<>();
          Stack<String> Historial= new Stack<>();
          Stack<String> Accesos= new Stack<>();
        // TODO code application logic here
        //visitar una nueva pagina(push)
        //retroceder Pop
        //ver pagina actual(peek)
        //ver historial completo
        System.out.println("--------->BIENVENIDO AL HISTORIAL");
        int opcion = 0;
        
    
          while (opcion != 8) {
              
               System.out.println(" SELECIONE UNA OPCION");
               System.out.println("1. VISITAR NUEVA PAGINA");
               System.out.println("2. RETROCEDER");
               System.out.println("3. PAGINA ACTUAL");
               System.out.println("4. HISTORIAL COMPLETO");
               System.out.println("5.AÑADIR ACCESOS");
               
               System.out.print("Opcion: ");
              
                   opcion = teclado.nextInt();
                   teclado.nextLine(); 
            

               switch (opcion) {
                   case 1:
                       
                       System.out.println("ACCESOS DIRECTOS"+Accesos);
                       
                	    System.out.print("QUE PAGINA QUIERE VISITAR");
                            System.out.println("--->  ");
            	        String nuevoElemento = teclado.nextLine();
            	        Historialc.push(nuevoElemento);
                        Historial.push(nuevoElemento);
            	        System.out.println("www."+nuevoElemento+".com");
                        System.out.println("---->");
                         System.out.println("---------------------------");
                          System.out.println("---------------------------");
                           System.out.println("---------------------------");
                            System.out.println("---------------------------");
                             System.out.println("---------------------------");
                              System.out.println("---------------------------");
                               System.out.println("---------------------------");
                               
                               System.out.println(nuevoElemento);
                       
                       
                       break;
                   case 2:
                       System.out.println("RETROCEDER"); 
                      System.out.println("retrocediendo" + Historial.pop());
                      System.out.println("www."+Historial.peek()+".com");
                      System.out.println("---->");
                         System.out.println("---------------------------");
                          System.out.println("---------------------------");
                           System.out.println("---------------------------");
                            System.out.println("---------------------------");
                             System.out.println("---------------------------");
                              System.out.println("---------------------------");
                               System.out.println("---------------------------");
                       break;
                   case 3:
                	
                       System.out.println("PAGINA ACTUAL"); 
                       if(Historial.isEmpty()==true){
                           System.out.println("NO A BUSCADO NINGUNA PAGINA");
                       }
                       else{
                       System.out.println(" " + Historial.peek());
                         System.out.println("www."+Historial.peek()+".com");
                      System.out.println("---->");
                         System.out.println("---------------------------");
                          System.out.println("---------------------------");
                           System.out.println("---------------------------");
                            System.out.println("---------------------------");
                             System.out.println("---------------------------");
                              System.out.println("---------------------------");
                               System.out.println("---------------------------");
                       }
                       break;
                   case 4:
                	System.out.println("HISTORIAL COMPLETO");
                        System.out.println("PAGINAS VISITADAS" + Historial.size());
                        System.out.println("historial"+Historialc);
                       break;
                  case 5:
                      System.out.println("acceso directo");
                          System.out.print("NUEVO ACCESO");
                            System.out.println("--->  ");
            	        String nuevoAcceso = teclado.nextLine();
            	        Accesos.push(nuevoAcceso);
                        
            	        System.out.println(nuevoAcceso);
                        System.out.println("---->"+Accesos);
                        System.out.print("NUEVO ACCESO AÑADIDO");
                        
                               
                               
                       
                      
                      break;
                   default:
                       System.out.println("Opcion invalida.");
               }
           }
           teclado.close();
       }
        
    }
    

