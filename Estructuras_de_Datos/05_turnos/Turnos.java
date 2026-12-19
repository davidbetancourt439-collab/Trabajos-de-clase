package TAREAs;


import javax.swing.JOptionPane;



public class Turnos {

    public static void main(String[] args) {

        

       // Se añade la capacidad (5) requerida por el constructor

        ColaArreglos<String> colaA = new ColaArreglos<>(5);

        ColaArreglos<String> colaB = new ColaArreglos<>(5);

        ColaArreglos<String> colaC = new ColaArreglos<>(5);

        

        int nuevoturno = 1;

        int n = 0;

          

        String menu = "--- MENÚ ---\n" +

                      "1. Solicitar turno\n" +

                      "2. Atender turno (Desencolar)\n" +

                      "3. Ver estado de las colas\n" +

                      "5. Salir\n\n" +

                      "Ingresa el número de tu opción(digite):";

        

        while (n != 5) {

            try {

                String input = JOptionPane.showInputDialog(null, menu, "Sistema de Turnos", JOptionPane.QUESTION_MESSAGE);

                

                if (input == null) { 

                    break; 

                }

                

                n = Integer.parseInt(input);

                

                switch (n) {

                    case 1:

                        String Nombre = JOptionPane.showInputDialog(null, "ingresa nombre", "Registro", JOptionPane.QUESTION_MESSAGE);

                        

                        

              String regexNombres = "^\\p{L}{3,15}+(?:\\s+(?:\\p{L}{1,15}['’])?\\p{L}{2,15}+(?:-[\\p{L}&&[^\\s]]{2,12}+)?){1,5}+$";









                       

                       

                        if (Nombre == null || Nombre.trim().isEmpty() || !Nombre.matches(regexNombres)) {

                            JOptionPane.showMessageDialog(null, "Nombre no valido", "intente de nuevo", JOptionPane.WARNING_MESSAGE);

                        } 

                        else {

                         

                            int solicitar_turno = JOptionPane.showConfirmDialog(null, "¿Quieres solicitar un turno?", "Solicitud", JOptionPane.YES_NO_OPTION);

                            if (solicitar_turno == JOptionPane.YES_OPTION) {

                                int cita_prev = JOptionPane.showConfirmDialog(null, "¿Tiene cita previa?", "Cita Previa", JOptionPane.YES_NO_OPTION);

                                int prioridad = JOptionPane.showConfirmDialog(null, "¿Es mujer embarazada, adulto mayor o discapacitado?", "Prioridad", JOptionPane.YES_NO_OPTION);

                                

                                String turno = Nombre + " - " + nuevoturno;

                                

                                try {

                                    if (prioridad == JOptionPane.YES_OPTION) {

                                        colaA.enqueue(turno);

                                        JOptionPane.showMessageDialog(null, "Turno asignado: " + turno, "Turno Creado", JOptionPane.INFORMATION_MESSAGE);

                                    } else if (cita_prev == JOptionPane.YES_OPTION) {

                                        colaB.enqueue(turno);

                                        JOptionPane.showMessageDialog(null, "Turno asignado: " + turno, "Turno Creado", JOptionPane.INFORMATION_MESSAGE);

                                    } else {

                                        colaC.enqueue(turno);

                                        JOptionPane.showMessageDialog(null, "Turno asignado: " + turno, "Turno Creado", JOptionPane.INFORMATION_MESSAGE);

                                    }

                                    

                                    nuevoturno++;

                                    

                                } catch (IllegalArgumentException e) {

                                    JOptionPane.showMessageDialog(null, "Error: La cola correspondiente está llena (Overflow).", "No se pudo asignar", JOptionPane.ERROR_MESSAGE);

                                }

                            }

                        }

                        break;

                        

                    case 2:

                        if (!colaA.isEmpty()) {

                            JOptionPane.showMessageDialog(null, "Llamando a ventanilla al turno: " + colaA.dequeue(), "Atendiendo00", JOptionPane.INFORMATION_MESSAGE);

                        } else if (!colaB.isEmpty()) {

                            JOptionPane.showMessageDialog(null, "Llamando a ventanilla al turno: " + colaB.dequeue(), "Atendiendo00", JOptionPane.INFORMATION_MESSAGE);

                        } else if (!colaC.isEmpty()) {

                            JOptionPane.showMessageDialog(null, "Llamando a ventanilla al turno: " + colaC.dequeue(), "Atendiendo00", JOptionPane.INFORMATION_MESSAGE);

                        } else {

                            JOptionPane.showMessageDialog(null, "No hay turnos pendientes por atender en ninguna fila.", "Fila Vacía", JOptionPane.WARNING_MESSAGE);

                        }

                        break;

                        

                    case 3:

                        String estado = "ESTADO DE LAS FILAS\n" +

                                        "Prioridad Alta (AAA): \n" + colaA.toString() + "\n" +

                                        "Prioridad Media (AAb): \n" + colaB.toString() + "\n" +

                                        "Prioridad Baja (ABC): \n" + colaC.toString();

                        JOptionPane.showMessageDialog(null, estado, "Estado de Turnos", JOptionPane.INFORMATION_MESSAGE);

                        break;

                        

                    case 5:

                        JOptionPane.showMessageDialog(null, "Saliendo del menú de turnos");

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