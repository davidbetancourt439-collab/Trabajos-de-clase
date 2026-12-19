/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package taller_1;

/**
 *
 * @author salacity410
 */
public class Taller_1 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        
       // constructor parametrizado
       System.out.println("parametrizado:");
      Cons_parametrizado consparame=new Cons_parametrizado("121","marca","MODELO",1999,"COLOR",2,"TIPO CONSTUMBILE",true,false);
      System.out.println(consparame.getVendido());
      System.out.println(consparame.getMarca());
      //constructor sobre carga
      System.out.println("sobre carga");
      Cons_sobrecarga carro1=new Cons_sobrecarga("placa");
      System.out.println(carro1.getPlaca());
      //constructor vacio
      System.out.println("vacio");
      Cons_vacio carro12= new Cons_vacio();
      System.out.println(carro12.getKilometraje());
      //constructor con validaciones
      System.out.println("validaciones:");
      cons_validaciones carro4=new cons_validaciones("111111","marc","2332",2000,"azul",2,"diesel",true,false);
      System.out.println(carro4.getAnnio());
      System.out.println(carro4.getDisponible());
      
    }
    }
    

