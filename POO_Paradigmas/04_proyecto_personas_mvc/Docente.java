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
public class Docente extends vista{
    public void datosDocente(){
        
        
              Docente correo1 = new Docente(); 
        
        Scanner teclado = new Scanner(System.in);
       
        String n1 = JOptionPane.showInputDialog(null, "profesion", "Ingreso ", JOptionPane.QUESTION_MESSAGE);
        if (n1 != null) {
            correo1.setProfesion(n1);
        }
        
        
        String A1 = JOptionPane.showInputDialog(null, "Dame especialidad ", "Ingreso ", JOptionPane.QUESTION_MESSAGE);
        if (A1 != null) {
            correo1.setEspecialidad(A1);
        }
        
        String A2 = JOptionPane.showInputDialog(null, "Dame Aula", "Ingreso ", JOptionPane.QUESTION_MESSAGE);
        if (A2 != null && !A2.trim().isEmpty()) {
            correo1.setAula(A2);
        }
   
        String d = JOptionPane.showInputDialog(null, "Dame Asignaturas ", "Ingreso de Datos", JOptionPane.QUESTION_MESSAGE);
        if (d != null) {
            correo1.setAsignaturas(d);
        }
        
        String tc = JOptionPane.showInputDialog(null, "Dame Salario :", "Ingreso de Datos", JOptionPane.QUESTION_MESSAGE);
        if (tc != null) {
            correo1.setSalario(tc);
        }

       
        System.out.println("profesion guardado: " + correo1.getProfesion());
        System.out.println("especialidad guardado: " + correo1.getEspecialidad());
        System.out.println("Aula detectada: " + correo1.getAula());
        System.out.println("Asignaturas institucional: " + correo1.getAsignaturas());
        System.out.println("Salario : " + correo1.getSalario());
    
        
        String mensajeExito = "¡Datos guardados correctamente!\n\n";
                               
                                
        JOptionPane.showMessageDialog(null, mensajeExito, "Resultados", JOptionPane.INFORMATION_MESSAGE);
    }
}
