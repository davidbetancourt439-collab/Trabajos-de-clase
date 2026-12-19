/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package parcialparadigmas2;

import java.util.regex.Pattern;
import java.util.Scanner;
import javax.swing.JOptionPane;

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
    //docente
    public String profesion;
    public String especialidad;
    public String aula;
    public String asignaturas;
    public String salario;
// Estudiante
    public String carrera;
    public String semestre;
    public String jornada;
    //administrativo
    public String cargo;
    public String area;
    public String getCargo() {
        return cargo;
    }

  
    public void setCargo(String cargo) {
        this.cargo = cargo;
    }
    
    
    public String getArea() {
        return area;
    }

    //Administrativo
    public void setArea(String area) {
        this.area = area;
    }
    
    
    public String getCarrera() {
        return carrera;
    }

    public void setCarrera(String carrera) {
        this.carrera = carrera;
    }

    public String getSemestre() {
        return semestre;
    }

    public void setSemestre(String semestre) {
        this.semestre = semestre;
    }

    public String getJornada() {
        return jornada;
    }

    //Estudiante
    public void setJornada(String jornada) {
        this.jornada = jornada;
    }
    
    public int getTamaño() {
        return tamaño;
    }

    public void setTamaño(int tamaño) {
        this.tamaño = tamaño;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getTelefonop() {
        return telefonop;
    }

    public void setTelefonop(String telefonop) {
        this.telefonop = telefonop;
    }

    public String getNombre2() {
        return Nombre2;
    }

    public void setNombre2(String Nombre2) {
        this.Nombre2 = Nombre2;
    }

    public String getApellido1() {
        return Apellido1;
    }

    public void setApellido1(String Apellido1) {
        this.Apellido1 = Apellido1;
    }

    public String getApellido2() {
        return apellido2;
    }

    public void setApellido2(String apellido2) {
        this.apellido2 = apellido2;
    }

    public String getProfesion() {
        return profesion;
    }

    public void setProfesion(String profesion) {
        this.profesion = profesion;
    }

    public String getEspecialidad() {
        return especialidad;
    }

    public void setEspecialidad(String especialidad) {
        this.especialidad = especialidad;
    }

    public String getAula() {
        return aula;
    }

    public void setAula(String aula) {
        this.aula = aula;
    }

    public String getAsignaturas() {
        return asignaturas;
    }

    public void setAsignaturas(String asignaturas) {
        this.asignaturas = asignaturas;
    }

    public String getSalario() {
        return salario;
    }

    public void setSalario(String salario) {
        this.salario = salario;
    }
   

  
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

        
     
   

    

