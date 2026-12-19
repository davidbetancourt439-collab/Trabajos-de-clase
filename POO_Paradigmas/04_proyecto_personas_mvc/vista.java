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
public class vista extends validadores  {

   
   
    //docente ,estudiante, administrativo
    
   




    public void datos(){
    vista correo1 = new vista();
    Docente Docente1 = new Docente();           
    ColaArreglo paquete = new ColaArreglo();
    Estudiante Estudiante1 = new Estudiante();
    Administrativo Administrativo1 = new Administrativo();
        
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

        String corr = JOptionPane.showInputDialog(null, "Dame tu correo :", "Ingreso de Datos", JOptionPane.QUESTION_MESSAGE);
        if (corr != null) {
            correo1.setCorreo(corr);
        }
                int esEstudiante = JOptionPane.showConfirmDialog(null, "¿Es estudiante?", "Prioridad", JOptionPane.YES_NO_OPTION);
        
        if (esEstudiante == JOptionPane.YES_OPTION) {
            Estudiante1.datosEstudiantes();      
        } else {
            int esDocente = JOptionPane.showConfirmDialog(null, "¿Es docente?", "Prioridad", JOptionPane.YES_NO_OPTION);
            
            if (esDocente == JOptionPane.YES_OPTION) {
                Docente1.datosDocente();
            } else {
                Administrativo1.datosAdministrativo();
            }
            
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
