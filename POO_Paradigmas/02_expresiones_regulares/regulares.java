/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pparadigmas_2;

import java.util.Scanner;
import javax.swing.JOptionPane;



/**
 *
 * @author salacity410
 */
public class regulares {
   


public static void main(String[] args){
   System.out.println("validaciones:");
      paradigmas_2 correo1=new paradigmas_2("davidbetancourt@hsdjjhds.edu.co","3209781591"," 3209781591"); 
     Scanner teclado=new Scanner(System.in);
        String n;
        String t1;
       

   
       
     String n1 = JOptionPane.showInputDialog(null, "Dame primer nombre ", "Ingreso ", JOptionPane.QUESTION_MESSAGE);
            if (n1 != null) {
                correo1.setNombre(n1);
            }
               String n2 = JOptionPane.showInputDialog(null, "Dame segundo nombre ", "Ingreso ", JOptionPane.QUESTION_MESSAGE);
            if (n2 != null) {
                correo1.setNombre2(n2);
            }
               String A1 = JOptionPane.showInputDialog(null, "Dame primer apellido ", "Ingreso ", JOptionPane.QUESTION_MESSAGE);
            if (A1 != null) {
                correo1.setApellido1(A1);
            }
               String A2 = JOptionPane.showInputDialog(null, "Dame segundo apellido ", "Ingreso ", JOptionPane.QUESTION_MESSAGE);
            if (A2 != null) {
                correo1.setApellido2(A2);
            }
   
     String d = JOptionPane.showInputDialog(null, "Dame una dirreccion ", "Ingreso de Datos", JOptionPane.QUESTION_MESSAGE);
            if (d != null) {
                correo1.setDir(d);
            }
            String tc = JOptionPane.showInputDialog(null, "Dame un numero de telefono :", "Ingreso de Datos", JOptionPane.QUESTION_MESSAGE);
            if (tc != null) {
                correo1.setTelefono(tc);
            }
            String g = JOptionPane.showInputDialog(null, "Dame tu correo institucional", JOptionPane.QUESTION_MESSAGE);
            if (g != null) {
                correo1.setCorreo(g);
            }
        
       String t = JOptionPane.showInputDialog(null, "Dame un numero de telefono internacional (con prefijo + o 00):", "Ingreso de Datos", JOptionPane.QUESTION_MESSAGE);
            if (t != null) {
                correo1.setTelefonop(t);
            }
        
        System.out.println("Telefono guardado: " + correo1.getTelefonop());
         System.out.println("Telefono guardado: " + correo1.getTelefono());
        System.out.println("Region detectada: " + correo1.getRegionMundial());
        System.out.println("correo institucional: " + correo1.getCorreo());
        System.out.println("primer nombre: " + correo1.getNombre());
        System.out.println("segundo nombre: " + correo1.getNombre2());
          System.out.println("primer apellido: " + correo1.getApellido1());
        System.out.println("segundo apellido: " + correo1.getApellido2());
        
        String mensajeExito = "¡Datos guardados correctamente!\n\n"
                                + "Correo: " + correo1.getCorreo() + "\n"
                                + "Celular Local: " + correo1.getTelefono() + "\n"
                                + "Tel. Internacional: " + correo1.getTelefonop() + "\n"
                                + "direccion: " + correo1.getDir()+ "\n"
                                + "Región detectada: " + correo1.getRegionMundial();
                                
            JOptionPane.showMessageDialog(null, mensajeExito, "Resultados", JOptionPane.INFORMATION_MESSAGE);

        
}
}
      
    



