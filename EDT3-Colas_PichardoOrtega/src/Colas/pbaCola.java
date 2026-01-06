package Colas;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class pbaCola {

    public static void invertirCola(String cad) {
        Cola cola= new Cola(cad.length());  //Creamos una cola del tamaño de la cadena recivida
        Object[] aux= new Object[cad.length()];  //Un arreglo auxiliar

        for (int i=0; i<cad.length(); i++) { //1. Se llena la cola con la cadena
            cola.insertQ(cad.charAt(i));
        }
        for (int i = 0; i < aux.length; i++) {  //2. Vaciar la cola en el arreglo auxiliar
            aux[i] = cola.removeQ();
        }
        for (int i = aux.length - 1; i >= 0; i--){  //3. Elementos copiados y cola vacía. Volvemos a insertarlos, pero en orden inverso
           cola.insertQ(aux[i]);
        }
        System.out.print(">> Cola invertida:"); //4. Mostrar la cola invertida
        while (!cola.empty()) {
            System.out.print(cola.removeQ());
        }
        System.out.println();
    }

    public static void main(String[] args) throws IOException {
        String cadena;
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        pbaCola objetoCola = new pbaCola();
        int op = 0;

        do {
            System.out.println();
            System.out.println("================ MENU COLAS ================");
            System.out.println("1. Invertir los elementos de una cola");
            System.out.println("2. Salir");
            System.out.println("--------------------------------------------");
            System.out.print(">> Ingresa una opcion: ");
            op = Integer.parseInt(br.readLine());
            System.out.println();

            switch (op) {
                case 1:
                    System.out.print("Ingresa una cadena: ");
                    cadena = br.readLine();
                    invertirCola(cadena);
                    break;

                case 2:
                    System.out.println("Saliendo...");
                    System.out.println();
                    break;

                default:
                    System.out.println("Opcion no valida");
                    System.out.println();
                    break;
            }
        }while (op != 2);
    }
}