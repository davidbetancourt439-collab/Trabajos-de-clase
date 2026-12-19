/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package parcialparadigmas2;

import java.util.Scanner;
import java.util.regex.Pattern;
import javax.swing.JOptionPane;

/**
 *
 * @author salacity410
 */
public class paradigmas_22 extends validadores  {

   
   
    
    
    public paradigmas_22() {
        
    }




    public void datos(){
        System.out.println("validaciones:");
        
        // AQUÍ SE INSTANCIA CON EL CONSTRUCTOR VACÍO
        paradigmas_22 correo1 = new paradigmas_22(); 
        
        Scanner teclado = new Scanner(System.in);
       
        String n1 = JOptionPane.showInputDialog(null, "Dame primer nombre ", "Ingreso ", JOptionPane.QUESTION_MESSAGE);
        if (n1 != null) {
            correo1.setNombre(n1);
        }
        
        String n2 = JOptionPane.showInputDialog(null, "Dame segundo nombre(opcional) ", "Ingreso ", JOptionPane.QUESTION_MESSAGE);
        if (n2 != null && !n2.trim().isEmpty()) {
            correo1.setNombre2(n2);
        }
        
        String A1 = JOptionPane.showInputDialog(null, "Dame primer apellido ", "Ingreso ", JOptionPane.QUESTION_MESSAGE);
        if (A1 != null) {
            correo1.setApellido1(A1);
        }
        
        String A2 = JOptionPane.showInputDialog(null, "Dame segundo apellido(opcional) ", "Ingreso ", JOptionPane.QUESTION_MESSAGE);
        if (A2 != null && !A2.trim().isEmpty()) {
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

        // Agregados los JOptionPane para teléfono internacional y correo, necesarios si ya no se pasan en el constructor
        String ti = JOptionPane.showInputDialog(null, "Dame un numero de telefono internacional :", "Ingreso de Datos", JOptionPane.QUESTION_MESSAGE);
        if (ti != null) {
            correo1.setTelefonop(ti);
        }

        String corr = JOptionPane.showInputDialog(null, "Dame tu correo :", "Ingreso de Datos", JOptionPane.QUESTION_MESSAGE);
        if (corr != null) {
            correo1.setCorreo(corr);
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
