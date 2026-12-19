/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package pparadigmas_2;

import javax.swing.JOptionPane;
import java.util.Scanner;
import java.util.Stack;
import java.util.regex.Pattern;

public class paradigmas_2 {
    private static final String REGEX = "^[\\w._%+-]+@[\\w.-]+\\.(edu|gov|org)(\\.[a-z]{2})?$";
    private static final Pattern PATRON = Pattern.compile(REGEX);
    
   
    private String correo;
    
   
    public paradigmas_2(String correo) {
        if (correo == null || correo.trim().isEmpty()) {
            throw new IllegalArgumentException("El correo no puede estar vacio");
        }
        if (!PATRON.matcher(correo).matches()) {
            throw new IllegalArgumentException("El correo debe ser un correo institucional valido");
        }
        this.correo = correo;
    }

    public static boolean esValido(String email) {
        if (email == null) return false;
        return PATRON.matcher(email).matches();
    }
    
  

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        if (correo == null || !PATRON.matcher(correo).matches()) {
            throw new IllegalArgumentException("Correo invalido");
        }
        this.correo = correo;
    }
}
