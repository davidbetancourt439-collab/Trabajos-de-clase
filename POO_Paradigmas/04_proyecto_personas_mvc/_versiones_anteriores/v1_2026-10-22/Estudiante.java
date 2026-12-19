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
public class Estudiante extends persona{
    
       public void datosEstudiantes(){
        
        
              Estudiante correo1 = new Estudiante(); 
        
        Scanner teclado = new Scanner(System.in);
       
        String n1 = JOptionPane.showInputDialog(null, "carrera", "Ingreso ", JOptionPane.QUESTION_MESSAGE);
        if (n1 != null) {
            correo1.setCarrera(n1);
        }
        
        
        String A1 = JOptionPane.showInputDialog(null, "Dame semestre", "Ingreso ", JOptionPane.QUESTION_MESSAGE);
        if (A1 != null) {
            correo1.setSemestre(A1);
        }
        
        String A2 = JOptionPane.showInputDialog(null, "Dame jornada", "Ingreso ", JOptionPane.QUESTION_MESSAGE);
        if (A2 != null && !A2.trim().isEmpty()) {
            correo1.setJornada(A2);
        }
   
       

       
        System.out.println("carrera guardado: " + correo1.getCarrera());
        System.out.println("semestre guardado: " + correo1.getSemestre());
        System.out.println("jornada detectada: " + correo1.getJornada());
        
    
        
        String mensajeExito = "¡Datos guardados correctamente!\n\n";
                               
                                
        JOptionPane.showMessageDialog(null, mensajeExito, "Resultados", JOptionPane.INFORMATION_MESSAGE);
    }
}
