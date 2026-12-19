/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package parcialparadigmas2;


import javax.swing.JOptionPane;

/**
 *
 * @author salacity410
 */

    public class ColaArreglo<T> extends modelo{
    

    // Constructor con capacidad definida
    public ColaArreglo(int capacidad) {
       
        if (capacidad <= 0) {
            throw new IllegalArgumentException("capacidad debe ser mayor a 0"); //[span_2](start_span)[span_2](end_span)
        }
        this.capacidad = capacidad;
        this.elementos = new Object[capacidad];
        this.frente = 0;
        this.fin = -1;
        this.tamaño = 0;
    }

    // Constructor por defecto (necesario porque Turnos.java lo instancia sin argumentos)
    public ColaArreglo() {
        this(100); 
    }

    public void enqueue(T elemento) {
        if (isFull()) {
            throw new RuntimeException("cola llena (overFlow)"); //[span_3](start_span)[span_3](end_span)
        }
        fin = (fin + 1) % capacidad;
        elementos[fin] = elemento;
        tamaño++;
    }

    @SuppressWarnings("unchecked")
    public T dequeue() {
        if (isEmpty()) {
            throw new RuntimeException("cola vacia (underflow)"); //[span_4](start_span)[span_4](end_span)
        }
        T dato = (T) elementos[frente];
        elementos[frente] = null; 
        frente = (frente + 1) % capacidad;
        tamaño--;
        return dato;
    }

    public T peek() {
        if (isEmpty()) {
            throw new IllegalStateException("cola vacia"); //[span_5](start_span)[span_5](end_span)
        }
        return (T) elementos[frente];
    }

    public boolean isEmpty() {
        return tamaño == 0;
    }

    public boolean isFull() {
        return tamaño == capacidad;
    }

    public int size() {
        return tamaño;
    }

    @Override
    public String toString() {
        if (isEmpty()) {
            return "[]";
        }
        StringBuilder sb = new StringBuilder("[");
        int actual = frente;
        for (int i = 0; i < tamaño; i++) {
            sb.append(elementos[actual]);
            if (i < tamaño - 1) {
                sb.append(", ");
            }
            actual = (actual + 1) % capacidad;
        }
        sb.append("]");
        return sb.toString();
    }
    public void paquetes(){
          ColaArreglo<String> colaA = new ColaArreglo<>(5);

        ColaArreglo<String> colaB = new ColaArreglo<>(5);

        ColaArreglo<String> colaC = new ColaArreglo<>(5);

        

        int nuevoturno = 1;
        int nuevoturno1=1;

        int nn = 0;

          

        String menu = "--- BODEGA ---\n" +   

                      "1. INGRESAR UN NUEVO PAQUETE\n" +

                      "2. DESPACHO DE PAQUETE\n" +

                      "3. VER ESTADO DE PAQUETES\n" +

                      "5. SALIR\n\n" +
                      
                      "6. VER ULTIMO PAQUETE \n\n" +
                      
                      "Ingresa el número de tu opción(digite):";

        

        while (nn != 5) {

            try {

                String input = JOptionPane.showInputDialog(null, menu, "Sistema de PAQUETES", JOptionPane.QUESTION_MESSAGE);

                

                if (input == null) { 

                    break; 

                }

                

                nn= Integer.parseInt(input);

                

                switch (nn) {

                    case 1:

                        String Nombre = JOptionPane.showInputDialog(null, "ingresa GUIA DE PAQUETE", "Registro", JOptionPane.QUESTION_MESSAGE);

         
                        if (Nombre == null || Nombre.trim().isEmpty() ) {

                            JOptionPane.showMessageDialog(null, "guia no valid", "intente de nuevo", JOptionPane.WARNING_MESSAGE);

                        } 

                        else {

                                 String NuevoPaqueteCiudado = JOptionPane.showInputDialog(null, "ingresa Ciudad de origen", "Registro", JOptionPane.QUESTION_MESSAGE);

                        	 String NuevoPaqueteCiudad = JOptionPane.showInputDialog(null, "ingresa Ciudad de destino", "Registro", JOptionPane.QUESTION_MESSAGE);

                        	 String NuevoPaquetePeso = JOptionPane.showInputDialog(null, "ingresa PESO EN KG DEL PAQUETE", "Registro", JOptionPane.QUESTION_MESSAGE);

                                int prioridad = JOptionPane.showConfirmDialog(null, "es express", "Prioridad", JOptionPane.YES_NO_OPTION);
                                
                                String turno1=Nombre + " - " + nuevoturno;
                                String turno = Nombre + " - " + nuevoturno+"-peso kg: "+NuevoPaquetePeso+"ciudad de destino: "+NuevoPaqueteCiudad+"ciudad de origen: "+NuevoPaqueteCiudado;

                                

                                try {

                                    if (prioridad == JOptionPane.YES_OPTION) {

                                        colaA.enqueue(turno1);
                                        colaC.enqueue(turno);

                                        JOptionPane.showMessageDialog(null, "Turno asignado: " + turno, "Turno Creado", JOptionPane.INFORMATION_MESSAGE);

                                    } else if (prioridad == JOptionPane.YES_OPTION) {

                                        

                                        JOptionPane.showMessageDialog(null, "Turno asignado: " + turno, "Turno Creado", JOptionPane.INFORMATION_MESSAGE);
                                        colaC.enqueue(turno);
                                        colaB.enqueue(turno1);
                                    } 

                                    

                                    nuevoturno++;

                                    nuevoturno1++;

                                } catch (IllegalArgumentException e) {

                                    JOptionPane.showMessageDialog(null, "Error: La cola correspondiente está llena (Overflow).", "No se pudo asignar", JOptionPane.ERROR_MESSAGE);

                                }

                            

                        }

                        break;

                        

                    case 2:

                        if (!colaA.isEmpty()) {

                            JOptionPane.showMessageDialog(null, "Llamando a ventanilla al turno: " + colaA.dequeue(), "despachando", JOptionPane.INFORMATION_MESSAGE);

                        } else if (!colaB.isEmpty()) {

                            JOptionPane.showMessageDialog(null, "Llamando a ventanilla al turno: " + colaB.dequeue(), "despachando", JOptionPane.INFORMATION_MESSAGE);

                        } 

                         else {

                            JOptionPane.showMessageDialog(null, "no hay envios pendientes", "Fila Vacía", JOptionPane.WARNING_MESSAGE);

                        }

                        break;

                        

                    case 3:

                        String estado = "ESTADO DE LAS FILAS\n" +

                                        "Prioridad Alta (AAA): \n" + colaA.toString() +" \n" +
                                        

                                        "Prioridad Media (AAb): \n" + colaB.toString() + "\n" +

                                        "Prioridad Baja (ABC): \n" + colaC.toString();

                        JOptionPane.showMessageDialog(null, estado, "Estado de paquetes", JOptionPane.INFORMATION_MESSAGE);

                        break;

                        

                    case 5:

                        JOptionPane.showMessageDialog(null, "Saliendo del menú de Paquetes");

                        break;

                        
                    case 6:
                    	System.out.println("datos del ultimo paquete");
                    	System.out.println(colaC.peek());
                    	break;
                  
                    default:

                        JOptionPane.showMessageDialog(null, "Opción no válida. ", "Opción inválida", JOptionPane.ERROR_MESSAGE);

                        break;

                }

            } catch (NumberFormatException e) {

                JOptionPane.showMessageDialog(null, "Por favor, ingresa un número válido.", "Error", JOptionPane.ERROR_MESSAGE);

            }

        }

    }
    }
    

   
