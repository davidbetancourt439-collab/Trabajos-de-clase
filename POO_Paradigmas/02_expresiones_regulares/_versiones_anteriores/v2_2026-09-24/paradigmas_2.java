package pparadigmas_2;

import java.util.regex.Pattern;

public class paradigmas_2 {
    private static final String REGEX = "^[\\w._%+-]+@[\\w.-]+\\.(edu|gov|org)(\\.[a-z]{2})?$";
    private static final Pattern PATRON = Pattern.compile(REGEX);
    
    // Validación para celular de Colombia (exactamente 10 dígitos y empieza con 3)
    private static final String regexTelefono = "^3\\d{9}$";
    private static final Pattern PATRON2 = Pattern.compile(regexTelefono);
     private static final String regexTelefonop = "^\\+?[1,3]\\d{1,14}$";
    private static final Pattern PATRON3 = Pattern.compile(regexTelefonop);
   
    private String correo;
    private String telefono; 
     private String telefonop; 
   
    public paradigmas_2(String correo, String telefono,String telefonop) {
        // Validación de correo
        if (correo == null || correo.trim().isEmpty()) {
            throw new IllegalArgumentException("El correo no puede estar vacio");
        }
        if (!PATRON.matcher(correo).matches()) {
            throw new IllegalArgumentException("El correo debe ser un correo institucional valido");
        }
        this.correo = correo;
        
        
        if (telefono == null || telefono.trim().isEmpty()) {
            throw new IllegalArgumentException("El telefono no puede estar vacio");
        }
        if (!PATRON2.matcher(telefono).matches()) {
            
            throw new IllegalArgumentException("El telefono debe ser un celular colombiano valido de 10 digitos (sin prefijo +57)");
        }
        this.telefono = telefono;
        if (!PATRON3.matcher(telefonop).matches()) {
            
            throw new IllegalArgumentException("numero invalido");
        }
        this.telefonop = telefonop;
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
    
    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        if (telefono == null || !PATRON2.matcher(telefono).matches()) {
            throw new IllegalArgumentException("Telefono invalido, debe ser de 10 digitos y empezar por 3");
        }
        this.telefono = telefono;
    }
        public String getTelefonop() {
        return telefonop;
    }

    public void setTelefonop(String telefonop) {
        if (telefonop == null || !PATRON3.matcher(telefonop).matches()) {
            throw new IllegalArgumentException("Telefono invalido, debe ser de 10 digitos y empezar por 3");
        }
        this.telefonop = telefonop;
    }
}