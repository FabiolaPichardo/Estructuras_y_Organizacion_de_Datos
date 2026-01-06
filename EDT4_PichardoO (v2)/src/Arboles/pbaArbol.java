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
            System.out.println("| 4. Recorrido por profundidad                   |");
            System.out.println("| 5. Recorrido por anchura                       |");
            System.out.println("| 6. Contar nodos                         *      |");
            System.out.println("| 7. Contar numeros pares                ***     |");
            System.out.println("| 8. Altura del árbol                   *****    | ");
            System.out.println("| 9. Verificar si un nodo es hoja      *******   |");
            System.out.println("| 10. Encontrar nodo mínimo           *********  |");
            System.out.println("| 11. Verificar balance del árbol        | |     |");
            System.out.println("| 0. Salir                               | |     |");
            System.out.println("==================================================");

            try {
                System.out.print("ELIGE UNA OPCION: ");
                op = Integer.parseInt(br.readLine());
            } catch (NumberFormatException e) {
            }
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
                                 * raiz del arbol"); }*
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
                    if (total == 0) {
                        System.out.println(" - Arbol vacio");
                    } else {
                        System.out.println(" - Total de nodos: " + total);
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
                    int altura = arbol.altura(arbol.getRaiz());
                    System.out.println(" >> Altura del arbol: " + altura);
                    break;

                case 9:
                    System.out.println(">> Verificar si un nodo es hoja");
                    System.out.print("   Ingresa el valor del nodo: ");
                    int valorHoja = Integer.parseInt(br.readLine());
                    Referencias refHoja = arbol.buscar(valorHoja);

                    if (refHoja.getHijo() != null) {
                        boolean esHoja = arbol.esHoja(refHoja.getHijo());
                        System.out.println(" - El nodo " + valorHoja + (esHoja ? " SI" : " NO") + " es hoja");
                    } else {
                        System.out.println(" - Nodo no encontrado");
                    }
                    break;

                case 10:
                    System.out.println(">> Encontrar nodo minimo");
                    NodoArbol minimo = arbol.encontrarMin(arbol.getRaiz());
                    if (minimo != null) {
                        System.out.println(" - El nodo minimo es: " + minimo.getInfo());
                    } else {
                        System.out.println(" - El árbol está vacio");
                    }
                    break;

                case 11:
                    System.out.println(">> Verificar balance del arbol");
                    boolean balanceado = arbol.esBalanceado(arbol.getRaiz());
                    System.out.println(" - El arbol " + (balanceado ? "es" : "no es") + " balanceado");
                    break;

                case 0:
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
