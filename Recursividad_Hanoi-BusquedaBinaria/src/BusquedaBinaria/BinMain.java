package BusquedaBinaria;
import java.util.Scanner;
public class BinMain{

    public static int BusquedaBinaria(int[] A, int dato, int inicio, int fin) {
        int mitad = (inicio + fin) / 2;

        if (A[mitad] == dato) return mitad;  //Caso base  
        if (inicio > fin) return -1;        
        if (dato < A[mitad]) return BusquedaBinaria(A, dato, inicio, mitad - 1); //Caso general
        return BusquedaBinaria(A, dato, mitad + 1, fin);
    }
    
    
    //Método de ordenación por Selección
    private static void seleccion(int[] arreglo) {
        /**
        if (!arrLleno) {
            System.out.println("El arreglo está vacío. Primero llene el arreglo (opción 1).");
            return;
        }**/
        
        int n = arreglo.length;
        for (int i = 0; i < n - 1; i++) {
            int minIndex = i;
            for (int j = i + 1; j < n; j++) {
                if (arreglo[j] < arreglo[minIndex]) {
                    minIndex = j;
                }
            }
            // Intercambiar el elemento mínimo encontrado con el primer elemento
            int temp = arreglo[minIndex];
            arreglo[minIndex] = arreglo[i];
            arreglo[i] = temp;
        }
        System.out.println("Arreglo ordenado con el método de Selección.");
    }
        
    
    
    public static void main(String[] args) {
        
        System.out.println("========== BUSQUEDA BINARIA ==========");
        Scanner leer = new Scanner(System.in); 
        
        int arr[] = {11, 27, 38, 40, 59, 66, 74, 82, 93, 105};
        System.out.print("Numero que buscas: ");
        int n = leer.nextInt();
        int pos = BusquedaBinaria(arr, n, 0, arr.length - 1);

        if (pos == -1) {
            System.out.println("- El numero no se encuentra en el arreglo:");          
        } else {
            System.out.println("- El numero esta en la posicion " + pos+" del arreglo");
        }
        System.out.print("  ");
        for (int i = 0; i < arr.length; i++) { //Para mostrar el arreglo
            System.out.print("["+arr[i]+"]");
        }
        System.out.println();
        System.out.println();
    }
}