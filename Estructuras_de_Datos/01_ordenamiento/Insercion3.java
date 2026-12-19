package insercion3;
import java.util.*;
import javax.swing.JOptionPane;

public class Insercion3 {

    public static void main(String[] args) {
    Scanner teclado = new Scanner(System.in);
    int arreglo[],nelementos,pos,aux;
    nelementos=Integer.parseInt(JOptionPane.showInputDialog("Digite el numero de nelementos: "));
        System.out.println("Digite el numero de elementos: ");
        arreglo=new int[nelementos];
        System.out.println("Digite el arreglo: ");
        for(int i=0;i<nelementos;i++ ){
            System.out.println((i+1)+ " Digite el numero: ");
            arreglo[i]=teclado.nextInt();
        }
        for(int i=0;i<nelementos;i++){
            pos=i;
            aux=arreglo[i];
            while((pos>0)&&(arreglo[pos-1]>aux)){
            arreglo[pos]=arreglo[pos-1];
            pos--;
            }
        arreglo[pos]=aux;
        }
    System.out.println("orden ascendente: ");
        for(int i=0;i<nelementos;i++){
            System.out.println(arreglo[i]+("  "));
        }      
    System.out.println("");
    System.out.println("Orden descendente: ");
        for(int i=(nelementos-1);i>0;i--){
            System.out.println(arreglo[i]+ "  ");
        }
    System.out.println("");    
    }
}
