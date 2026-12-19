/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package parcialparadigmas2;

import java.util.regex.Pattern;

/**
 *
 * @author salacity410
 */
public class modelo {

    public modelo() {
    }
    public Object[] elementos;
    public  int frente;
    public int tamaño;
    public int fin;
    public int capacidad;
    public String correo;
    public String telefono; 
    public String telefonop;
    public String Nombre;
    public String Nombre2;
    public String Apellido1;
    public String apellido2;
    public String ciudad;
    public String guia;
    public int Express;

  
    public Object[] getElementos() {
        return elementos;
    }

    public void setElementos(Object[] elementos) {
        this.elementos = elementos;
    }

    public int getFrente() {
        return frente;
    }

    public void setFrente(int frente) {
        this.frente = frente;
    }

    public int getFin() {
        return fin;
    }

    public void setFin(int fin) {
        this.fin = fin;
    }

    public int getCapacidad() {
        return capacidad;
    }

    public void setCapacidad(int capacidad) {
        this.capacidad = capacidad;
    }

 

   
 
    public String getCiudad() {
        return ciudad;
    }

    public void setCiudad(String ciudad) {
        this.ciudad = ciudad;
    }

    public String getGuia() {
        return guia;
    }

    public void setGuia(String guia) {
        this.guia = guia;
    }

    public int getExpress() {
        return Express;
    }

    public void setExpress(int Express) {
        this.Express = Express;
    }

  
    public String getNombre() {
        return Nombre;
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

        // Verifica que quede al menos un número antes de intentar sacar el charAt(0)
        if (soloNumeros.isEmpty()) {
             return "Región desconocida";
        }

        // 2. Extraemos el primer dígito para identificar la zona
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

        
     
   

    

