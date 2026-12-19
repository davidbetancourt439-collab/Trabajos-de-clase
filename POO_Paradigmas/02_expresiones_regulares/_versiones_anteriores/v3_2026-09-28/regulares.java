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
       

   
       
   
     String d = JOptionPane.showInputDialog(null, "Dame una dirreccion ", "Ingreso de Datos", JOptionPane.QUESTION_MESSAGE);
            if (d != null) {
                correo1.setDir(d);
            }
        
        
       String t = JOptionPane.showInputDialog(null, "Dame un numero de telefono internacional (con prefijo + o 00):", "Ingreso de Datos", JOptionPane.QUESTION_MESSAGE);
            if (t != null) {
                correo1.setTelefonop(t);
            }
        
        System.out.println("Telefono guardado: " + correo1.getTelefonop());
        System.out.println("Region detectada: " + correo1.getRegionMundial());
        System.out.println("Telefono internacional registrado: " + correo1.getTelefonop());
       
        
        String mensajeExito = "¡Datos guardados correctamente!\n\n"
                                + "Correo: " + correo1.getCorreo() + "\n"
                                + "Celular Local: " + correo1.getTelefono() + "\n"
                                + "Tel. Internacional: " + correo1.getTelefonop() + "\n"
                                + "direccion: " + correo1.getDir()+ "\n"
                                + "Región detectada: " + correo1.getRegionMundial();
                                
            JOptionPane.showMessageDialog(null, mensajeExito, "Resultados", JOptionPane.INFORMATION_MESSAGE);

        
}
}
      
    



