package pparadigmas_2;

import java.util.regex.Pattern;

public class paradigmas_2 {
    private static final String REGEX = "^[\\w._%+-]+@[\\w.-]+\\.(edu|gov|org)(\\.[a-z]{2})?$";
    private static final Pattern PATRON = Pattern.compile(REGEX);
    
    // Validación para celular de Colombia (exactamente 10 dígitos y empieza con 3)
    private static final String regexTelefono = "^3\\d{12}$";
    private static final Pattern PATRON2 = Pattern.compile(regexTelefono);
// Expresión Regular con la lista EXACTA de códigos de país ITU (sin rangos inventados ni generalizaciones)
private static final String regexTelefonop = "^(\\+|00)?(?=(?:[^\\d]*\\d){7,15}$)(1|7|2[078]|21[1-368]|22\\d|23[0-8]|24[0-589]|25[0-8]|26\\d|29[017-9]|3[0-469]|35\\d|37\\d|38[0-25-9]|4[013-9]|42[013-5]|5[1-8]|5[09]\\d|6[0-6]|67[02-9]|68[0-35-9]|69[0-2]|8[1246]|85[02356]|87[08]|88[06]|9[0-58]|96[0-8]|97[0-79]|99[1-68])(?=[\\s\\-\\(]|\\d+$)([\\s\\-]?|\\(\\d{1,4}\\)[\\s\\-]?)\\d{1,4}([\\s\\-]?\\d{1,4}){1,3}$";
    private static final Pattern PATRON3 = Pattern.compile(regexTelefonop);
    private static final String regexDireccion = "^(?i)(cl|cr|kr|ac|ak|tv|cc|dg|cll|cra|trans|circunvalar|av|avenida|calle)\\.?\\s*\\d{1,3}\\s*(?:[A-Za-z]|BIS)?\\s*(?:#)?\\s*\\d{1,3}\\s*(?:[A-Za-z])?\\s*[-]?\\s*\\d{1,3}$";
   private static final Pattern PATRON4 = Pattern.compile(regexDireccion);
    private String correo;
    private String telefono; 
     private String telefonop; 

    public String getDir() {
        return dir;
    }

    public void setDir(String dir) {
        if (dir == null || !PATRON4.matcher(dir).matches()) {
            throw new IllegalArgumentException("direccion invalida");
        }
        this.dir = dir;
    }
     private String dir;
   
    public paradigmas_2(String correo, String telefono,String telefonop) {
        // Validación de correo
      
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

            throw new IllegalArgumentException("pais invalido");
        }
        this.telefonop = telefonop;
    }

public String getRegionMundial() {
        if (this.telefonop == null || this.telefonop.isEmpty()) {
            return "Región desconocida";
        }

        // 1. Limpiamos el texto para dejar solo los números
        String soloNumeros = this.telefonop.replaceAll("[^0-9]", "");
        
        
        if (this.telefonop.trim().startsWith("00")) {
            soloNumeros = soloNumeros.substring(2);
        }

        
        char zona = soloNumeros.charAt(0);

        
        switch (zona) {
            case '1': 
                return "Norteamérica y el Caribe (Zona 1)";
            case '2': 
                return "África (Zona 2)";
            case '3': 
            case '4': 
                return "Europa (Zonas 3 y 4)";
            case '5': 
                return "Latinoamérica y el Caribe (Zona 5)";
            case '6': 
                return "Oceanía y Sudeste Asiático (Zona 6)";
            case '7': 
                return "Rusia y Kazajistán (Zona 7)";
            case '8': 
                return "Asia Oriental y Servicios Especiales (Zona 8)";
            case '9': 
                return "Medio Oriente, Asia Central y Sur de Asia (Zona 9)";
            default: 
                return "Zona no identificada";
        }
    }
}