/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package parcialparadigmas2;

import java.util.Scanner;
import javax.swing.JOptionPane;

/**
 *
 * @author salacity410
 */
public class Administrativo extends persona {
        public void datosAdministrativo(){
        
        
              Administrativo correo1 = new Administrativo(); 
        
        Scanner teclado = new Scanner(System.in);
       
        String n1 = JOptionPane.showInputDialog(null, "cargo", "Ingreso ", JOptionPane.QUESTION_MESSAGE);
        if (n1 != null) {
            correo1.setCargo(n1);
        }
        
        
        String A1 = JOptionPane.showInputDialog(null, "Dame Area", "Ingreso ", JOptionPane.QUESTION_MESSAGE);
        if (A1 != null) {
            correo1.setArea(A1);
        }
        
        String A2 = JOptionPane.showInputDialog(null, "Dame salario", "Ingreso ", JOptionPane.QUESTION_MESSAGE);
        if (A2 != null && !A2.trim().isEmpty()) {
            correo1.setSalario(A2);
        }
   
       

       
        System.out.println("carrera guardado: " + correo1.getCargo());
        System.out.println("semestre guardado: " + correo1.getArea());
        System.out.println("jornada detectada: " + correo1.getSalario());
        
    
        
        String mensajeExito = "¡Datos guardados correctamente!\n\n";
                               
                                
        JOptionPane.showMessageDialog(null, mensajeExito, "Resultados", JOptionPane.INFORMATION_MESSAGE);
    }
}
