/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pparadigmas_2;

import java.util.regex.Pattern;

/**
 *
 * @author salacity410
 */
public class cons_validaciones {

 


  private String correo;
    private static final String REGEX = "^[\\w._%+-]+@[\\w.-]+\\.(edu|gov|org)(\\.[a-z]{2})?$";
    private static final Pattern PATRON = Pattern.compile(REGEX);
 
    
    
        
  public cons_validaciones(String correo) {
        if (correo == null || correo.trim().isEmpty()) {
            throw new IllegalArgumentException("correo no puede estar vacio");
        }
        if(correo==null||!PATRON.matcher(correo).matches()){
            throw new IllegalArgumentException("el correo deb ser un correo institucional valido");
        }
        
this.correo=correo;
        
    }
     public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }
}
    

