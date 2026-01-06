package Hanoi;
import java.util.Scanner;
public class HanoiMain {

    public static void Hanoi(int numeroDiscos, int origen, int auxiliar, int destino) {
        if (numeroDiscos == 1) {
            System.out.println("- Mover disco de " + origen + " a " + destino);
        } else {
            Hanoi(numeroDiscos - 1, origen, destino, auxiliar);
            System.out.println("- Mover disco de " + origen + " a " + destino);
            Hanoi(numeroDiscos - 1, auxiliar, origen, destino);
        }
    } 
        
    public static void main(String[] args) {
        Scanner leer = new Scanner(System.in);
        int numero;
        System.out.println("========== TORRE DE HANOI =========");
        System.out.print("Numero de discos de la torre: ");
        numero = leer.nextInt();
        System.out.println();
        System.out.println(">> Debes hacer estos movimientos:");
        Hanoi(numero, 1, 2, 3);
        System.out.println();
    }
}