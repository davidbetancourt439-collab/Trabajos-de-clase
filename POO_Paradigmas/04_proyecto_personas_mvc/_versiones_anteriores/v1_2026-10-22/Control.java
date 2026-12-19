/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package parcialparadigmas2;

import javax.swing.JOptionPane;


public class Control extends modelo {
    Docente Docente1 = new Docente();           
    ColaArreglo paquete = new ColaArreglo();
    persona dtp = new persona();
    Estudiante Estudiante1 = new Estudiante();
    Administrativo Administrativo1 = new Administrativo();

    public void controlar() {
          Docente Docente1 = new Docente();           
    ColaArreglo paquete = new ColaArreglo();
    persona dtp = new persona();
    Estudiante Estudiante1 = new Estudiante();
    Administrativo Administrativo1 = new Administrativo();
        dtp.datos();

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
    }
}

