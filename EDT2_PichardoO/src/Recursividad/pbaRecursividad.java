package Recursividad;
import java.util.Scanner;
public class pbaRecursividad {

    //case8
    public static void mostrarSecFib(int n){
        Recursividad fibo = new Recursividad();
        System.out.print("- Secuencia Fibonacci: ");
        for (int i = 0; i < n; i++) {
            System.out.print(fibo.fibonacci(i+1)+" ");
        }
        System.out.println("");
    }
    
    //case 11
    public static int buscarMayor(int arr[]){
        int mayor = 0;
        for (int i = 0; i < arr.length; i++) {
            if(arr[i]>mayor) mayor=arr[i];                        
        } return mayor;       
    }
    
    
    public static void main(String[] args) {
        
        Recursividad obj = new Recursividad();
        Scanner leer = new Scanner(System.in); 
        int op;
        do{
        System.out.println("");
        System.out.println("==================== RECURSIVIDAD ====================");
        System.out.println("1. Factorial de un numero");
        System.out.println("2. Potencia");
        System.out.println("3. Suma de una secuencia");
        System.out.println("4. Tabla de multiplicar");
        System.out.println("5. Sumar multiplos de 3 ");
        System.out.println("6. Sumar los numeros de un arreglo predefinido");
        System.out.println("7. Sumar los numeros pares de un arreglo predefinido");
        System.out.println("8. Obtener el numero Fibonacci dada una posicion");
        System.out.println("9. Contar los numeros mayores a 10 de un arreglo");
        System.out.println("10. Buscar un numero en un arreglo");
        System.out.println("11. Encontrar el numero mayor de un arreglo");
        System.out.println("12. Retornar una cadena invertida");
        System.out.println("13. Salir");
        System.out.println("------------------------------------------------------");
        System.out.print(">> Elige una opcion: ");
        op = leer.nextInt();
        
        switch(op){
            case 1:
                System.out.println();
                System.out.print("Dime un numero: ");
                int fac = leer.nextInt();
               // Recursividad factorial = new Recursividad();
                System.out.print("- Su factorial es: "+obj.fact(fac));
                System.out.println("");
                break;   
                
            case 2:
                System.out.println();
                System.out.print("Numero base: ");
                int base = leer.nextInt();              
                System.out.print("Valor del exponente: ");
                int exp = leer.nextInt();
               // Recursividad potencia = new Recursividad();
                System.out.print("- La potencia es: "+obj.pot(base, exp));
                System.out.println();
                break;
                
            case 3:
                System.out.println();
                System.out.print("Dime un numero: ");
                int num = leer.nextInt();
              //Recursividad sumSec = new Recursividad();
                System.out.print("- La suma de la sucecion es: "+obj.sumarSecuencia(num));  
                System.out.println();
                break;
                
            case 4:
                System.out.println();
                System.out.print("Dime un numero: ");
                int n = leer.nextInt();
                int i = 10;
                //Recursividad tablaMult = new Recursividad();   
                System.out.println("- Tabla del "+n+":");
                obj.tablaMultiplicar(n,i);
                System.out.println("");
                break;
                
            case 5:
                System.out.println();      
                System.out.print("Elige un multiplo de 3: ");
                int lim = leer.nextInt();
                //Recursividad multiplo3 = new Recursividad();
                if(lim%3 == 0){
                    int suma = obj.sumarMultiplos(lim);
                    System.out.println("- La suma de los multiplos de 3 hasta "+lim+" es : " + suma);                 
                }else{
                    System.out.println("  "+lim+" no es multiplo de 3");
                    System.out.println("- Debes sumar multiplos de 3");
                }
                System.out.println("");
                break;
                
            case 6:
                System.out.println();
                int[] Arr = {5, 10, 15, 20}; 
                System.out.print("El arreglo es: ");
                for (int j = 0; j < Arr.length; j++) {
                    System.out.print("["+Arr[j]+"] ");
                }
                System.out.println();
                System.out.print("Elige una posicion para sumar: ");
                int pos = leer.nextInt();
                //Recursividad sumaArr = new Recursividad();
                    if (pos < 0 || pos >= Arr.length) {
                       System.out.println("- Posicion fuera del rango del arreglo");
                    } else {
                        int suma = obj.sumarArreglo(Arr, pos);
                        System.out.println("- La suma es: "+suma);
                    }
                System.out.println();
                break;
                
            case 7:
                System.out.println();
                int[] arrPar = {2, 3, 4, 5};
                System.out.print("El arreglo es: ");
                for (int j = 0; j <arrPar.length; j++) {
                    System.out.print("["+arrPar[j]+"]");            
                    }
                System.out.println();
               // Recursividad sumaPar = new Recursividad();
                int suma = obj.sumarPar(arrPar, 3);
                System.out.println("- La suma es: "+suma);
                System.out.println();
                break;
                
            case 8: 
                System.out.println();
               // Recursividad fibo = new Recursividad();
                System.out.print("Posicion a consultar: ");
                int fi = leer.nextInt();
                System.out.println("- El numero es: "+obj.fibonacci(fi));
                mostrarSecFib(fi);               
                System.out.println();
                break;
                
            case 9: 
                System.out.println();
                int[] arrC9 = {15, 5, 7, 12};
                System.out.print("Arreglo: ");
                for (int j = 0; j < arrC9.length; j++) {
                    System.out.print("["+arrC9[j]+"]");
                }
                System.out.println();
               // Recursividad mayores = new Recursividad();               
               // int cuenta = obj.contarMayorA10(arrC9, 3);
                System.out.println("- Numeros mayores a 10: "+obj.contarMayorA10(arrC9, 3));
                System.out.println();
                break;
                
            case 10:
                System.out.println();
                int arrB[] = {13, 56, 74, 32};               
                System.out.print("Numero que buscas: ");
                int busco = leer.nextInt();            
                //boolean encontro = buscar.buscarNum(arrB, 3, busco);
                int encontro = obj.buscarNum(arrB, arrB.length-1, busco);
                //encontro es igual a i
                if(encontro == -1){
                    System.out.println("- El numero NO existe ");
                }else{        
                    System.out.println("- El numero EXISTE en la posicon "+encontro);
                }
                
                System.out.print(" - Arreglo: ");
                for (int j = 0; j < arrB.length; j++) {
                    System.out.print("["+arrB[j]+"]");
                }
                System.out.println();           
                System.out.println();
                break;
                
            case 11:
                System.out.println();
                int arr11[]={10, 77, 16, 27};
                System.out.print("- Arrelo: ");
                for (int j = 0; j < arr11.length; j++) {
                    System.out.print("["+arr11[j]+"]");
                }
                System.out.println();              
                System.out.println("- El mayor es: "+ buscarMayor(arr11)+"  (usando un for)");
                
                //Con recursividad
                System.out.println("- El mayor es: "+obj.buscarMayor(arr11, 3, 0));
                System.out.println();
                break;
                
            case 12:
                System.out.println();
                char cadena[]={'n', 'o', 'r', 'a'};
               // System.out.println("- Cadena original: " + String.valueOf(cadena));
                System.out.print("- La cadena es: ");
                for (int j = 0; j < cadena.length; j++) {
                    System.out.print(cadena[j]);
                }
                System.out.println();
                System.out.print("- Cadena invertida: ");
                obj.invertirCadena(cadena, cadena.length-1);
                System.out.println();               
                break;  
                
            case 13:
                System.out.println("Saliendo...");
                System.out.println();
                break;
                
            default:
                System.out.println("Opcion no valida");
                break;
        }
        }while(op!=13);
    }
}