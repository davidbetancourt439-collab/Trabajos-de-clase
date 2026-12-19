
import java.util.regex.Pattern;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author salacity410
 */
public class expresionesregulares {
private static final String REGEX="^[\\w._%+-]+@[\\w.-]\\.[A-Za-z]{2,6}$";
private static final Pattern PATRON= Pattern.compile(REGEX);
public static boolean esValido(String email){
    if(email==null) return false;
    return PATRON.matcher(email).matches();
}
public static void main(String[] args){
    String[]correos={
        "david@gmail.com",
        "pe.cause@gaa.pe",
        null
    };
    for(String c: correos){
        System.out.printf("-35s-> %s%n",
                String.valueOf(c),
                esValido(c) ?"valido":"invalido");
    }
}
}

   

