/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package poo_2026_09;

/**
 *
 * @author salacity410
 */
public class Persona {

    public String getId() {
        return Id;
    }

    public String getNom() {
        return nom;
    }
     public String getApellido() {
        return apellido;
    }

     
    private String Id;
    private String nom;
    private String apellido;

   
    public Persona(String Id){
        this(Id,"","");
    }
    public Persona(String Id,String nom){
        this(Id,nom,"");
    }
    public Persona(String Id,String nom,String apellido){
        this.Id=Id;
        this.nom=nom;
        this.apellido=apellido;
    }
    
}
