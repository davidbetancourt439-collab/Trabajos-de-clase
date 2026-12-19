package parcialparadigmas2;

import java.util.regex.Pattern;

/**
 * Clase Validadores que extiende de {@link modelo}.
 * Contiene todas las expresiones regulares y reglas de validación necesarias para 
 * garantizar la integridad de los datos heredados de la clase modelo.
 * 
 * @author salacity410
 */
public class validadores extends modelo {

    // ==========================================
    // EXPRESIONES REGULARES Y PATRONES COMPILADOS
    // ==========================================

    // Correo institucional (.edu, .gov, .org, opcional país)
    public static final String REGEX = "^[\\w._%+-]+@[\\w.-]+\\.(edu|gov|org)(\\.[a-z]{2})?$";
    public static final Pattern PATRON = Pattern.compile(REGEX);
    
    // Celular en Colombia (10 dígitos e inicia por 3)
    public static final String regexTelefono = "^3\\d{9}$";
    public static final Pattern PATRON2 = Pattern.compile(regexTelefono);

    // Lista de códigos de país ITU-T
    public static final String regexTelefonop = "^(\\+|00)?(?=(?:[^\\d]*\\d){7,15}$)(1|7|2[078]|21[1-368]|22\\d|23[0-8]|24[0-589]|25[0-8]|26\\d|29[017-9]|3[0-469]|35\\d|37\\d|38[0-25-9]|4[013-9]|42[013-5]|5[1-8]|5[09]\\d|6[0-6]|67[02-9]|68[0-35-9]|69[0-2]|8[1246]|85[02356]|87[08]|88[06]|9[0-58]|96[0-8]|97[0-79]|99[1-68])(?=[\\s\\-\\(]|\\d+$)([\\s\\-]?|\\(\\d{1,4}\\)[\\s\\-]?)\\d{1,4}([\\s\\-]?\\d{1,4}){1,3}$";
    public static final Pattern PATRON3 = Pattern.compile(regexTelefonop);

    // Dirección con nomenclatura urbana colombiana
    public static final String regexDireccion = "^(?i)(?:(?:avenida|av)\\s+)?(calle|cll|cl|carrera|cra|cr|kr|avenida|av|transversal|trans|tv|diagonal|dg|circular|cc|circunvalar)\\.?\\s*\\d{1,3}(?:\\s*(?:bis|[a-z]|sur|norte|este|oeste)){0,4}\\s*#\\s*\\d{1,3}(?:\\s*(?:bis|[a-z]|sur|norte|este|oeste)){0,4}\\s*-\\s*\\d{1,3}(?:\\s*(?:bis|[a-z]|sur|norte|este|oeste)){0,4}$";
    public static final Pattern PATRON4 = Pattern.compile(regexDireccion);

    // Nombres (sólo letras, tildes, de 3 a 15 caracteres)
    public static final String REGEXNombre = "^[a-zA-ZáéíóúÁÉÍÓÚüÜñÑ]{3,15}$";
    public static final Pattern PATRON5 = Pattern.compile(REGEXNombre);

    public static final String REGEXNombre2 = "^[a-zA-ZáéíóúÁÉÍÓÚüÜñÑ]{3,15}$";
    public static final Pattern PATRON6 = Pattern.compile(REGEXNombre2);

    // Apellidos (soporta apellidos compuestos)
    public static final String REGEXApellido1 = "^(?:\\p{L}{1,15}['’])?\\p{L}{2,15}+(?:-[\\p{L}&&[^\\s]]{2,12}+)?(?:\\s+(?:\\p{L}{1,15}['’])?\\p{L}{2,15}+(?:-[\\p{L}&&[^\\s]]{2,12}+)?){0,2}+$";
    public static final Pattern PATRON7 = Pattern.compile(REGEXApellido1);

    public static final String REGEXApellido2 = "^(?:\\p{L}{1,15}['’])?\\p{L}{2,15}+(?:-[\\p{L}&&[^\\s]]{2,12}+)?(?:\\s+(?:\\p{L}{1,15}['’])?\\p{L}{2,15}+(?:-[\\p{L}&&[^\\s]]{2,12}+)?){0,2}+$";
    public static final Pattern PATRON8 = Pattern.compile(REGEXApellido2);

    // Nuevos patrones de validación para campos adicionales
    public static final String REGEX_TEXTO_GENERAL = "^[a-zA-ZáéíóúÁÉÍÓÚüÜñÑ0-9\\s\\-\\.\\#]+$";
    public static final Pattern PATRON_TEXTO = Pattern.compile(REGEX_TEXTO_GENERAL);

    public static final String REGEX_NUMERICO_POSITIVO = "^[0-9]+(\\.[0-9]{1,2})?$";
    public static final Pattern PATRON_NUMERICO = Pattern.compile(REGEX_NUMERICO_POSITIVO);

    // ==========================================
    // ATRIBUTOS PROPIOS DE LA CLASE
    // ==========================================
    private String dir;

    // ==========================================
    // VALIDACIONES: NOMBRES Y APELLIDOS
    // ==========================================

  
    public void setNombre(String Nombre) {
        if (Nombre == null || !PATRON5.matcher(Nombre).matches()) {
            throw new IllegalArgumentException("Nombre invalido");
        }
        this.Nombre = Nombre;
    }

    @Override
    public String getNombre2() {
        return Nombre2;
    }

    @Override
    public void setNombre2(String Nombre2) {
        if (Nombre2 == null || !PATRON6.matcher(Nombre2).matches()) {
            throw new IllegalArgumentException("Nombre invalido");
        }
        this.Nombre2 = Nombre2;
    }

    @Override
    public String getApellido1() {
        return Apellido1;
    }

    @Override
    public void setApellido1(String Apellido1) {
        if (Apellido1 == null || !PATRON7.matcher(Apellido1).matches()) {
            throw new IllegalArgumentException("Nombre invalido");
        }
        this.Apellido1 = Apellido1;
    }

    @Override
    public String getApellido2() {
        return apellido2;
    }

    @Override
    public void setApellido2(String apellido2) {
        if (apellido2 == null || !PATRON8.matcher(apellido2).matches()) {
            throw new IllegalArgumentException("Nombre invalido");
        }
        this.apellido2 = apellido2;
    }

    // ==========================================
    // VALIDACIONES: CONTACTO Y DIRECCIÓN
    // ==========================================

    public String getDir() {
        return dir;
    }

    public void setDir(String dir) {
        if (dir == null || !PATRON4.matcher(dir).matches()) {
            throw new IllegalArgumentException("direccion invalida");
        }
        this.dir = dir;
    }

    public static boolean esValido(String email) {
        if (email == null) return false;
        return PATRON.matcher(email).matches();
    }

    @Override
    public String getCorreo() {
        return correo;
    }

    @Override
    public void setCorreo(String correo) {
        if (correo == null || !PATRON.matcher(correo).matches()) {
            throw new IllegalArgumentException("Correo invalido");
        }
        this.correo = correo;
    }

    @Override
    public String getTelefono() {
        return telefono;
    }

    @Override
    public void setTelefono(String telefono) {
        if (telefono == null || !PATRON2.matcher(telefono).matches()) {
            throw new IllegalArgumentException("Telefono invalido, debe ser de 10 digitos y empezar por 3");
        }
        this.telefono = telefono;
    }

    @Override
    public String getTelefonop() {
        return telefonop;
    }

    @Override
    public void setTelefonop(String telefonop) {
        if (telefonop == null || !PATRON3.matcher(telefonop).matches()) {
            throw new IllegalArgumentException("pais invalido");
        }
        this.telefonop = telefonop;
    }

    // ==========================================
    // VALIDACIONES: DOCENTE
    // ==========================================

    @Override
    public void setProfesion(String profesion) {
        if (profesion == null || !PATRON_TEXTO.matcher(profesion.trim()).matches()) {
            throw new IllegalArgumentException("Profesion invalida");
        }
        this.profesion = profesion.trim();
    }

    @Override
    public void setEspecialidad(String especialidad) {
        if (especialidad == null || !PATRON_TEXTO.matcher(especialidad.trim()).matches()) {
            throw new IllegalArgumentException("Especialidad invalida");
        }
        this.especialidad = especialidad.trim();
    }

    @Override
    public void setAula(String aula) {
        if (aula == null || aula.trim().isEmpty()) {
            throw new IllegalArgumentException("Aula invalida");
        }
        this.aula = aula.trim();
    }

    @Override
    public void setAsignaturas(String asignaturas) {
        if (asignaturas == null || asignaturas.trim().isEmpty()) {
            throw new IllegalArgumentException("Asignaturas invalidas");
        }
        this.asignaturas = asignaturas.trim();
    }

    @Override
    public void setSalario(String salario) {
        if (salario == null || !PATRON_NUMERICO.matcher(salario.trim()).matches()) {
            throw new IllegalArgumentException("Salario invalido, debe ser un valor numerico positivo");
        }
        this.salario = salario.trim();
    }

    // ==========================================
    // VALIDACIONES: ESTUDIANTE
    // ==========================================

    @Override
    public void setCarrera(String carrera) {
        if (carrera == null || !PATRON_TEXTO.matcher(carrera.trim()).matches()) {
            throw new IllegalArgumentException("Carrera invalida");
        }
        this.carrera = carrera.trim();
    }

    @Override
    public void setSemestre(String semestre) {
        try {
            int valSemestre = Integer.parseInt(semestre.trim());
            if (valSemestre < 1 || valSemestre > 12) {
                throw new IllegalArgumentException();
            }
            this.semestre = String.valueOf(valSemestre);
        } catch (Exception e) {
            throw new IllegalArgumentException("Semestre invalido, debe ser un numero entre 1 y 12");
        }
    }

    @Override
    public void setJornada(String jornada) {
        if (jornada == null || (!jornada.equalsIgnoreCase("Diurna") 
            && !jornada.equalsIgnoreCase("Nocturna") 
            && !jornada.equalsIgnoreCase("Mixta"))) {
            throw new IllegalArgumentException("Jornada invalida (Debe ser Diurna, Nocturna o Mixta)");
        }
        this.jornada = jornada.trim();
    }

    // ==========================================
    // VALIDACIONES: ADMINISTRATIVO
    // ==========================================

    @Override
    public void setCargo(String cargo) {
        if (cargo == null || !PATRON_TEXTO.matcher(cargo.trim()).matches()) {
            throw new IllegalArgumentException("Cargo invalido");
        }
        this.cargo = cargo.trim();
    }

    @Override
    public void setArea(String area) {
        if (area == null || !PATRON_TEXTO.matcher(area.trim()).matches()) {
            throw new IllegalArgumentException("Area invalida");
        }
        this.area = area.trim();
    }

    // ==========================================
    // VALIDACIONES: ENVÍOS Y CIUDAD
    // ==========================================

    @Override
    public void setCiudad(String ciudad) {
        if (ciudad == null || !PATRON_TEXTO.matcher(ciudad.trim()).matches()) {
            throw new IllegalArgumentException("Ciudad invalida");
        }
        this.ciudad = ciudad.trim();
    }

    @Override
    public void setGuia(String guia) {
        if (guia == null || guia.trim().isEmpty()) {
            throw new IllegalArgumentException("Guia invalida");
        }
        this.guia = guia.trim();
    }

    @Override
    public void setExpress(int Express) {
        if (Express < 0 || Express > 1) {
            throw new IllegalArgumentException("Tipo Express invalido (0 para No, 1 para Si)");
        }
        this.Express = Express;
    }

    // ==========================================
    // VALIDACIONES: ESTRUCTURA DE DATOS (COLA)
    // ==========================================

    @Override
    public void setCapacidad(int capacidad) {
        if (capacidad <= 0) {
            throw new IllegalArgumentException("La capacidad debe ser mayor a 0");
        }
        this.capacidad = capacidad;
    }

    @Override
    public void setTamaño(int tamaño) {
        if (tamaño < 0) {
            throw new IllegalArgumentException("El tamaño no puede ser negativo");
        }
        this.tamaño = tamaño;
    }

    @Override
    public void setFrente(int frente) {
        if (frente < 0) {
            throw new IllegalArgumentException("El indice frente no puede ser negativo");
        }
        this.frente = frente;
    }

    @Override
    public void setFin(int fin) {
        if (fin < 0) {
            throw new IllegalArgumentException("El indice fin no puede ser negativo");
        }
        this.fin = fin;
    }

    @Override
    public void setElementos(Object[] elementos) {
        if (elementos == null) {
            throw new IllegalArgumentException("El arreglo de elementos no puede ser nulo");
        }
        this.elementos = elementos;
    }
}
