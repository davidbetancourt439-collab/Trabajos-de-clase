package Universidad;

import java.util.Random;
import java.util.Stack;



public class matrizchar {

	  public static void main(String[] args) {
        Stack<Character> pila = new Stack<>();
        Stack<String> pilacor = new Stack<>();
       
        char[] caracteres = {'*', 'T'};
        char[][] matriz = new char[4][4];
        Random random = new Random();

       
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                
                int indiceAleatorio = random.nextInt(caracteres.length);
                matriz[i][j] = caracteres[indiceAleatorio];
            }
        }
        
        for(int i = 0; i < matriz.length; i++) {
            for(int j = 0; j < matriz[i].length; j++) {
                System.out.println("Elemento en [" + i + "][" + j + "] = " + matriz[i][j]);
                
                if(matriz[i][j] == '*') {
                    boolean tienecamino = false;

                    
                    if(j < matriz[i].length - 1 && matriz[i][j+1] == '*') {
                        tienecamino = true;
                    }
                 
                    if(j > 0 && matriz[i][j-1] == '*') {
                        tienecamino = true;
                    }
                    
                    if(i < matriz.length - 1 && matriz[i+1][j] == '*') {
                        tienecamino = true;
                    }
                   
                    if(i > 0 && matriz[i-1][j] == '*') {
                        tienecamino = true;
                    }
                    
                  
                    if(tienecamino) {
                        pila.push(matriz[i][j]);
                        pilacor.push("cordenadas["+i+"] ["+j+"]");
                    }
                }
            }    
        }
        System.out.println("Pila resultante: " + pila );
        System.out.println("Pila resultante: " + pilacor );
    }

}