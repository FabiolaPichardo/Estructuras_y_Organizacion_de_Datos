/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package edt3.PoyE13;

import java.io.InputStreamReader;
import java.io.BufferedReader;
import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author Windows 10
 */
public class Lecturas {
    //CLASE QUE SERVIRA PARA PODER TENER LAS EXCEPCIONES DEL PROGRAMA
    
    private static InputStreamReader isr = new InputStreamReader (System.in);
    private static BufferedReader br = new BufferedReader (isr);
    
     public static int ReadInteger (boolean b)
    {
        //ESTRUCTURA REPETITIVA PARA NO DEJAR SALIR AL USUARIO HASTA QUE INGRESE UN VALOR VALIDO
        //SOLO HABRA SALIDA POR EL RETURN HASTA QUE CUMPLA LA CONDICION
        do {
            try {
                return Integer.parseInt(br.readLine());
            } catch (IOException ioex) {
                System.out.println("OCURRIO UN ERROR DE E/S");
            } catch(NumberFormatException nfex){
                System.out.println("EL DATO INGRESADO NO ES VALIDO");
            } catch(Exception e){
                System.out.println("ERROR..."+e.getMessage());
            }
            System.out.println("<<<   INGRESE UN NUMERO ENTERO VÁLIDO   >>>");
        } while (b);
        //ESTE DATO SOLO SE COLOCA PARA CUMPLIR CON EL REQUERIMIENTO DEL METODO
        //NUNCA SE VA A LLEGAR HASTA ESTE VALOR
        return -1;
    }
     
    public static double ReadDouble(boolean b){
        //ESTRUCTURA REPETITIVA PARA NO DEJAR SALIR AL USUARIO HASTA QUE INGRESE UN VALOR VALIDO
        //SOLO HABRA SALIDA POR EL RETURN HASTA QUE CUMPLA LA CONDICION
        do {
            try {
                double numero = Double.parseDouble(br.readLine());
                if (numero <= 0) {
                    System.out.println("EL NÚMERO DEBE SER MAYOR A CERO");
                } else {
                    return numero;
                }
            } catch (IOException ioex) {
                System.out.println("OCURRIÓ UN ERROR DE E/S");
            } catch (NumberFormatException nfex) {
                System.out.println("EL DATO INGRESADO NO ES VÁLIDO");
            } catch (Exception e) {
                System.out.println("ERROR..." + e.getMessage());
            }

            System.out.println("<<<   INGRESE UN NÚMERO DECIMAL VÁLIDO MAYOR A CERO   >>>");
        } while (b);
        return -1.0;
    }
    
    //METODO QUE NOS PERMITA INGRESAR UNICAMENTE LETRAS
    //METODO QUE SE VA A OCUPAR PARA VALIDAR UN NOMBRE
    public static String ReadString (boolean b){
        do {
            try {
                //EN LA VARIBALE QUE LEE DESDE TECLADO
                String cadena = br.readLine();
                //USO DEL METODO PARA VALIDAR LETRAS
                if (ValidaLetras(cadena)) {
                    return cadena;
                }
            } catch (Exception e) {
                System.out.println("ERROR...");
            }
            System.out.println("NO SE ADMITE CARACTER ESPECIAL O NUMEROS");
            System.out.print("INGRESE UN NUEVO DATO: ");
        } while (b);
        return " ";
    }
    
    //METODO QUE VALIDA SOLO LETRAS
    //SE USARA SOLO PARA EL METODO READSTRING
    private static boolean ValidaLetras (String cadena)
    {
        boolean letra = true;
        //USAREMOS UN FOR PARA RECORRER LA CADENA 
        for (int i = 0; i < cadena.length(); i++) {
            if ((cadena.toUpperCase().charAt(i)< 65 || cadena.toUpperCase().charAt(i) > 90) && cadena.charAt(i) != 32) {
                return false;
            }
        }
        return letra;
    }

    
}
