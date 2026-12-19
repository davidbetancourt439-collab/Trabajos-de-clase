/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package poo_2026_09;

/**
 *
 * @author salacity410
 */
public class POO_2026_09 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
      Persona persona1=new Persona("10111");
      Persona persona2=new Persona("10132","david");
      Persona persona3=new Persona("10142","dad","alimaña");
   
      System.out.println(persona1.getId());
      System.out.println(persona2.getNom()+" "+persona2.getId());
      System.out.println(persona3.getNom()+" "+persona3.getApellido());
      
    }
    
}
