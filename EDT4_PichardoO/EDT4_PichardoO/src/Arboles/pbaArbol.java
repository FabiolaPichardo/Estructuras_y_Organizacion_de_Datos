package Arboles;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class pbaArbol {

    public static void main(String[] args) throws IOException {
        Arbol arbol = new Arbol();
        Arbol arbol2 = new Arbol();
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int op = 0;

        do {
            System.out.println();
            System.out.println("==================================================");
            System.out.println("================== MENU ARBOLES ==================");
            System.out.println("| 1. Insertar valores en un arbol binario        |");
            System.out.println("| 2. Eliminar un nodo del arbol                  |");
            System.out.println("| 3. Buscar un nodo                              |");
            System.out.println("| 4. Recorrido por profundidad             *     |");
            System.out.println("| 5. Recorrido por anchura                ***    |");
            System.out.println("| 6. Contar nodos                        *****   |");
            System.out.println("| 7. Contar numeros pares               *******  |");
            System.out.println("| 8. Salir                                | |    |");
            System.out.println("==================================================");
            
            try {
                System.out.print("ELIGE UNA OPCION: ");
                op = Integer.parseInt(br.readLine());                            
            } catch (NumberFormatException e) { }
            System.out.println("");

            switch (op) {

                case 1:
                    System.out.println(">> Insertar valores (escribe '*' para terminar)");
                    while (true) {
                        System.out.print(" Ingresa un valor: ");
                        String valor = br.readLine();

                        if (valor.equals("*")) {
                            break;
                        }

                        try {
                            int numero = Integer.parseInt(valor);
                            arbol.insert(new NodoArbol(numero));
                        } catch (NumberFormatException e) {
                            System.out.println(" - Error: '" + valor + "' no es valido");
                        }
                    }
                    System.out.println("");
                    break;

                case 2:
                    System.out.println(">> Eliminacion en Arbol ('*' para terminar)");
                    while (true) {
                        System.out.print(" Ingresa el valor a eliminar: ");
                        String valor = br.readLine();

                        if (valor.equals("*")) {
                            break;
                        }

                        try {
                            int val = Integer.parseInt(valor);
                            NodoArbol rem = arbol.remove(val);
                            if (rem != null) {
                                System.out.println("  - Valor eliminado: " + rem.getInfo());
                                rem.setDer(null);
                                rem.setIzq(null);
                                System.out.print("  - En Arbol 2:");
                                arbol2.insert(rem); //Lo que eliminamos en arbol se va a arbol2
                            } else {
                                System.out.println("  - El valor no se encuentra");
                            }
                        } catch (NumberFormatException e) {
                            System.out.println("  Error: '" + valor + "' no es un número valido");
                        }
                    }
                    System.out.println("");
                    break;

                case 3:
                    System.out.println(">> Buscar un nodo (escribe '*' para terminar)");
                    while (true) {
                        System.out.print("Buscar el nodo: ");
                        String nodo = br.readLine();

                        if (nodo.equals("*")) {
                            break;
                        }

                        try {
                            int numero = Integer.parseInt(nodo);
                            Referencias buscado = arbol.buscar(numero);

                            //verificar
                            if (buscado.getHijo() != null) {
                                System.out.println(" - Encontrado! ");
                                /**
                                 * if (buscado.getPadre() != null) {
                                 * System.out.println("Su padre es: " +
                                 * buscado.getPadre().getInfo()); } else if
                                 * (buscado.getPadre() == null){
                                 * System.out.println(buscado.getInfo()+" es
                                 * raiz del arbol");
                                }*
                                 */
                            } else {
                                System.out.println(" - No encontrado");
                            }
                        } catch (NumberFormatException e) {
                            System.out.println(" Error: '" + nodo + "' no es valido");
                        }
                    }
                    System.out.println("");
                    break;

                case 4:
                    System.out.println(">> Recorridos por profundidad: ");
                    System.out.print(" - Recorrido Preorden: ");
                    arbol.preOrden(arbol.getRaiz());
                    System.out.println("");
                    System.out.print(" - Recorrido Inorden: ");
                    arbol.inOrden(arbol.getRaiz());
                    System.out.println("");
                    System.out.print(" - Recorrido Postorden: ");
                    arbol.postOrden(arbol.getRaiz());
                    System.out.println();
                    System.out.println();
                    break;

                case 5:
                    System.out.print(">> Recorrido por anchura: ");
                    arbol.recorridoAnchura();
                    System.out.println("");
                    System.out.println("");
                    break;

                case 6:
                    System.out.println(">> Contar los Nodos del arbol");
                    int total = arbol.contarNodos(arbol.getRaiz(), 0);
                    if(total == 0){ System.out.println(" - Arbol vacio");
                    }
                    else{ System.out.println(" - Total de nodos: " + total);
                    }
                    System.out.println("");
                    break;

                case 7:
                    System.out.println(">> Contar los numeros pares en el arbol");
                    int pares = arbol.contarPares(arbol.getRaiz(), 0);                   
                    System.out.println(" - Total: " + pares);
                    System.out.println("");
                    break;

                case 8:
                    System.out.println("Saliendo...");
                    System.out.println("");
                    break;

                default:
                    System.out.println("Opcion no valida");
                    System.out.println();
                    break;
            }
        } while (op != 8);
    }
}
