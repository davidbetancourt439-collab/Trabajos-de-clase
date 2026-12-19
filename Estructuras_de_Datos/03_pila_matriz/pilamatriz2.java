package Universidad;

import java.util.Stack;

public class pilamatriz2 {

	  public static void main(String[] args) {
        Stack<Integer> pila = new Stack<>();
        Stack<String> pilacor = new Stack<>();
        int[][] matriz = new int[][] {
            {1, 1, 1, 0},
            {0, 0, 0, 0},
            {0, 1, 1, 1},
            {0, 0, 1, 0},
            {1, 0, 0, 1},
            {0, 1, 0, 1}
        };
        
        for(int i = 0; i < matriz.length; i++) {
            for(int j = 0; j < matriz[i].length; j++) {
                System.out.println("Elemento en [" + i + "][" + j + "] = " + matriz[i][j]);
                
                if(matriz[i][j] == 0) {
                    boolean tienecamino = false;

                    
                    if(j < matriz[i].length - 1 && matriz[i][j+1] == 0) {
                        tienecamino = true;
                    }
                 
                    if(j > 0 && matriz[i][j-1] == 0) {
                        tienecamino = true;
                    }
                    
                    if(i < matriz.length - 1 && matriz[i+1][j] == 0) {
                        tienecamino = true;
                    }
                   
                    if(i > 0 && matriz[i-1][j] == 0) {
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
