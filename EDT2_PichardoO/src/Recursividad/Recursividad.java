package Recursividad;

public class Recursividad {
    
    public int fact(int n) {
        if (n == 0) return 1;
        return n*fact(n-1);
    }

    public int pot (int base, int exp){
        if (exp == 0) return 1;
        return base * pot(base, exp-1);
    }
    /**
     * Potencia
     * b^p = 2^3 = 2*2*2 = 2*2^2 = b*b^(p-1) --> Caso general
     *       2^2 = 2*2
     *       2^1 = 2*1
     *       2^0 = 1   ---> Caso base: si p==0 , 1
     */
    
    public int sumarSecuencia(int n){
        if (n==0) return 0;
        if (n==1) return 1;
        //suma = suma+n
        return n + sumarSecuencia(n-1);
    }
    /**
     * Suma secuencia  1 + 2 +...+ n
     * Si n=5 -> 1 +2 +3 +4 +5
     *           1             ----> Caso base
     *       suma()+2                    _
     *             3  +3        suma()+3  |
     *                 6 +4     suma()+4   > Caso general
     *                   10 +5  suma()+5  |                         -
     */

    
    public void tablaMultiplicar(int n, int i){
        if (i==0) return;
        if (i>=1) {                  
            tablaMultiplicar(n, i-1);
            System.out.println("   "+n+" x "+i+" = "+(n*i));
        }  
    }
    /**
     * Tabla de multiplicar 1 a 10
     * n=5, i= 10 a 1
     * n*i, n*(i-1)
     */
    
    public int sumarMultiplos(int limite) {
        if (limite == 3) return 3;
        return limite+sumarMultiplos(limite-3);     
    }
    /**
     * Sumar los multiplos de 3 dado un límite
     * 1. Perdir el limite
     * 2. El limite debe ser multiplo de 3
     * 3. Sumar multiplos de 3 hasta el limite dado
     * limi%3 == 0
     */
    
    public int sumarArreglo(int[] A, int pos){
        //if (pos==0) return A[0];
        if (pos == -1) return 0;
        return sumarArreglo(A, pos-1)+A[pos];
    }
    
    public int sumarPar(int[] P, int i){
        if(i==-1) return 0;
        if(P[i]%2 ==0)
            return sumarPar(P, i-1)+P[i];
        else
            return sumarPar(P, i-1);
    }
    
    public int fibonacci(int n){
        if(n==1) return 0;
        if(n==2) return 1;
        return fibonacci(n-1)+fibonacci(n-2);
    }   
    //
    
    public int contarMayorA10(int m[], int i){
        if(i==-1) return 0;
        if (m[i]>10)       
            return 1+contarMayorA10(m, i-1);
        else
            return contarMayorA10(m, i-1);
    }
    
    public int buscarNum(int b[], int i, int busco){
        if(i < 0) return -1;
        if(b[i]==busco) return i;
        return buscarNum(b, i-1, busco);
    }   
    /**
     * 
    public boolean buscarNum(int b[], int i, int busco){
        if(b[i]==busco) return true;  
        if(i==0) return false;      
        return buscarNum(b, i-1, busco);
    }
    */
    
    public int buscarMayor(int arr[], int i, int mayor){
        if(i==-1) return mayor;
        if (arr[i]>mayor)  return buscarMayor(arr, i-1, arr[i]);          
        return buscarMayor(arr, i-1, mayor);      
    }
    
    public void invertirCadena(char cad[], int i){
        if(i<0) return;
        System.out.print(cad[i]);
        invertirCadena(cad, i-1);
    }
}

