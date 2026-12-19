package parcialparadigmas2;

import java.util.regex.Pattern;
import java.util.Scanner;
import javax.swing.JOptionPane;

/**
 * Clase Modelo que encapsula información personal, profesional, académica y administrativa.
 * También almacena atributos para la gestión de una estructura de datos tipo Cola (Queue)
 * y un método utilitario para la clasificación geográfica de prefijos telefónicos.
 * 
 * @author salacity410
 */
public class modelo {

    // ==========================================
    // ATRIBUTOS PARA ESTRUCTURA DE DATOS (COLA)
    // ==========================================
    public Object[] elementos; // Arreglo para almacenar los elementos de la cola
    public int frente;         // Índice que apunta al inicio de la cola
    public int tamaño;         // Cantidad actual de elementos almacenados
    public int fin;            // Índice que apunta al final de la cola
    public int capacidad;      // Capacidad máxima soportada por la cola

    // ==========================================
    // ATRIBUTOS DE INFORMACIÓN PERSONAL Y DE CONTACTO
    // ==========================================
    public String correo;      // Correo electrónico
    public String telefono;    // Teléfono de contacto local
    public String telefonop;   // Teléfono con prefijo internacional
    public String Nombre;      // Primer nombre
    public String Nombre2;     // Segundo nombre
    public String Apellido1;   // Primer apellido
    public String apellido2;   // Segundo apellido
    public String ciudad;      // Ciudad de residencia
    public String guia;        // Número o código de guía
    public int Express;        // Indicador o tipo de servicio express

    // ==========================================
    // ATRIBUTOS DEL ROL: DOCENTE
    // ==========================================
    public String profesion;    // Título profesional
    public String especialidad; // Área de especialización
    public String aula;         // Aula asignada
    public String asignaturas;  // Materias o asignaturas impartidas
    public String salario;      // Remuneración económica

    // ==========================================
    // ATRIBUTOS DEL ROL: ESTUDIANTE
    // ==========================================
    public String carrera;      // Programa académico o carrera profesional
    public String semestre;     // Semestre cursado actualmente
    public String jornada;      // Jornada de estudio (diurna, nocturna, etc.)

    // ==========================================
    // ATRIBUTOS DEL ROL: ADMINISTRATIVO
    // ==========================================
    public String cargo;        // Cargo que desempeña en la institución
    public String area;         // Área o departamento de adscripción

    /**
     * Constructor por defecto de la clase modelo.
     */
    public modelo() {
    }

    // ==========================================
    // MÉTODOS GETTERS Y SETTERS
    // ==========================================

    // --- Administrativo ---
    public String getCargo() {
        return cargo;
    }

    public void setCargo(String cargo) {
        this.cargo = cargo;
    }

    public String getArea() {
        return area;
    }

    public void setArea(String area) {
        this.area = area;
    }

    // --- Estudiante ---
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

    public void setJornada(String jornada) {
        this.jornada = jornada;
    }

    // --- Estructura de Datos (Cola) ---
    public int getTamaño() {
        return tamaño;
    }

    public void setTamaño(int tamaño) {
        this.tamaño = tamaño;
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

    // --- Datos de Contacto y Personales ---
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

    public String getNombre() {
        return Nombre;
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

    // --- Docente ---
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

    // --- Envíos / Ubicación ---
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

    // ==========================================
    // LÓGICA DE NEGOCIO / MÉTODOS ESPECIALES
    // ==========================================

    /**
     * Determina la región mundial a la que pertenece el número de teléfono con prefijo (`telefonop`).
     * Limpia la cadena de caracteres no numéricos y analiza el primer dígito según el estándar ITU-T.
     * 
     * @return String Nombre de la región geográfica identificada o un mensaje predeterminado.
     */
    public String getRegionMundial() {
        // Valida si el atributo telefonop está nulo o vacío
        if (this.telefonop == null || this.telefonop.isEmpty()) {
            return "Región desconocida";
        }

        // 1. Limpieza de texto: Elimina cualquier carácter que no sea un dígito numérico
        String soloNumeros = this.telefonop.replaceAll("[^0-9]", "");
        
        // Remueve el prefijo de salida internacional común "00" si está presente al inicio
        if (this.telefonop.trim().startsWith("00")) {
            soloNumeros = soloNumeros.substring(2);
        }

        // Verifica que la cadena contenga al menos un número tras el formateo
        if (soloNumeros.isEmpty()) {
             return "Región desconocida";
        }

        // 2. Extrae el primer dígito para categorizar la zona mundial
        char zona = soloNumeros.charAt(0);

        // Mapea la zona según el Estándar Telefónico Internacional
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

        
     
   

    

