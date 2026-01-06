package edt1pichardoo;

import java.util.Scanner;
import java.util.ArrayList;

public class EDT1PichardoO {

    /**
     * Escribe el metodo que reciva como parametros... 
     * 1. Memoria estática 
     * 2. Memoria dinámica - ArrayList 
     * 3. fin
     */
    public static void llenarArreglo(int X[]) {
        for (int i = 0; i < X.length; i++) {
            X[i] = (int) (Math.random() * 5);     //como random genera doubles lo transformamos a entero multiplcando por int
            //random.nextInt(100)    // Genera números aleatorios entre 0 y 99
        }
    }

    public static void llenarLista(ArrayList<Integer> X, int tam) {
        for (int i = 0; i < tam; i++) {
            X.add((int) (Math.random() * 5));  //Llena el ArrayList
        }
    }

    public static int sumar(int A[], int B[]) {
        int suma = 0;
        for (int i = 0; i < A.length; i++) {
            int N = A[i];
            for (int j = 0; j < B.length && j < N; j++) {
                suma += B[j];
            }
        }
        return suma;
    }

    public static int sumarListas(ArrayList<Integer> A, ArrayList<Integer> B) {
        int suma = 0;
        for (int i = 0; i < A.size(); i++) {
            int N = A.get(i);
            for (int j = 0; j < B.size() && j < N; j++) {
                suma += B.get(j);
            }
        }
        return suma;
    }

    public static void mostrarArreglo(int Y[]) {
        for (int i = 0; i < Y.length; i++) {
            System.out.print("[" + Y[i] + "]");
        }
    }

    public static void mostrarLista(ArrayList<Integer> Y) {
        for (int i = 0; i < Y.size(); i++) {
            System.out.print("[" + Y.get(i) + "]");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        Scanner leer = new Scanner(System.in);
        int op = 0;
        do {
            System.out.println("========== OPCIONES ===========");
            System.out.println("1. Memoria estática");
            System.out.println("2. Memoria dinámica");
            System.out.println("3. Salir");
            System.out.print(">> Selecciona una opcion: ");
            op = leer.nextInt();

            switch (op) {
                case 1:
                    System.out.println();
                    // Solicitar el tamaño de los arreglos
                    System.out.print("Tamaño para arreglo A: ");
                    int tamA = leer.nextInt();
                    System.out.print("Tamaño para arreglo B: ");
                    int tamB = leer.nextInt();

                    int A[] = new int[tamA];
                    int B[] = new int[tamB];

                    // Llenar los arreglos con valores aleatorios
                    llenarArreglo(A);
                    llenarArreglo(B);

                    // Mostrar los arreglos
                    System.out.print("  - Arreglo A: ");
                    mostrarArreglo(A);
                    System.out.println();
                    System.out.print("  - Arreglo B: ");
                    mostrarArreglo(B);
                    System.out.println();

                    // Llamar al metodo sumar y mostrar el resultado
                    int resultado = sumar(A, B);
                    System.out.println("  - La suma es: " + resultado);
                    System.out.println();
                    break;

                case 2:
                    System.out.println();
                    System.out.print("Tamaño para arreglo A: ");
                    tamA = leer.nextInt();
                    System.out.print("Tamaño para arreglo B: ");
                    tamB = leer.nextInt();

                    ArrayList<Integer> ListA = new ArrayList<>();
                    ArrayList<Integer> ListB = new ArrayList<>();

                    // Llenar los arreglos con valores aleatorios
                    llenarLista(ListA, tamA);
                    llenarLista(ListB, tamB);

                    //Despliega listas
                    System.out.print("  - Arreglo A: ");
                    mostrarLista(ListA);
                    System.out.print("  - Arreglo B: ");
                    mostrarLista(ListB);

                    //Hacer la suma
                    int resultadoMD = sumarListas(ListA, ListB);
                    System.out.println("  - La suma es: " + resultadoMD);

                    // Remover primer elemento de cada lista
                    if (!ListA.isEmpty()) {
                        int xA = ListA.remove(0);  // Elimina el primer elemento
                        System.out.println("    >Eliminar: " + xA);
                    }

                    if (!ListB.isEmpty()) {
                        int xB = ListB.remove(0);  // Elimina el primer elemento
                        System.out.println("    >Eliminar: " + xB);
                    }                   
                             System.out.println();
                    break;

                case 3:
                    System.out.println("Saliendo...");
                    System.out.println();
                    break;

                default:
                    System.out.println("Opcion no valida");
                    System.out.println();
                    break;
            }
        } while (op != 3);
    }

}

/**
 * LÓGICA: 1. Se pide el tamaño de los arreglos al usuario 2. Se crean los
 * arreglos del tamaño indicado con valores aleatorios 3. Se muestran los
 * arreglos 4. Se hace la suma de arreglos 5. Se muestra el resultado de la suma
 */
