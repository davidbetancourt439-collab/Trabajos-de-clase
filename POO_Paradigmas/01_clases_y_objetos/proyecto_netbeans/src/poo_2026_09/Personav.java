/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package poo_2026_09;


/**
 *
 * @author salacity410
 */
public class Personav {
        
    private String Id;
    private String Nombre;
    private String Apellido;
    private int Edad;
    
    public Personav(String Id, String Nombre, String Apellido, int Edad){
    if(Id==null||Id.trim().isEmpty()){
        throw new IllegalArgumentException("ID no puede estar vacio");
        
    }
     
    
   
        if(Edad<0||Edad>120){
        throw new IllegalArgumentException("Edad no valida");
        }
        if(Id.length()>10||Id.length()<6){
               throw new IllegalArgumentException("Id no valido");
        }
        
   this.Id=Id;
   this.Edad=Edad;
   this.Nombre=Nombre;
   this.Apellido=Apellido;
           
    
    
    }public String getId() {
            return Id;
        }

        public String getNombre() {
            return Nombre;
        }

        public String getApellido() {
            return Apellido;
        }

        public int getEdad() {
            return Edad;
        }
}
    
