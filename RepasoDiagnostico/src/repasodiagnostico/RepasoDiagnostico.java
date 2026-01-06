package repasodiagnostico;
import java.util.Stack;
import java.util.LinkedList;

public class RepasoDiagnostico {

    public static void main(String[] args) {
        
        //Llamar un metodo No Estático: Debes crear un objeto que lo llame
        RepasoDiagnostico obj1 = new RepasoDiagnostico();
        obj1.sumar();
        
        
        //ARREGLOS
        //Declaracion: tipoDato + nombre + corchetes
        int numeros[];
        //Creación: nombre = new tipoDato[tamaño]
        numeros = new int[5];           
        //Declaración y creación:
        int numeros3[] = new int[4];
        //o asignar los elementos de una vez:
        int numeros4[] = {5, 6, 7, 8};
        int[] numeros2 = {1, 2, 3, 4};       
        //Asignación manual: nombre[posicion] = valor;
        numeros[0] = 9;
        numeros[1] = 10;
        
        
        /*ESTRUCTURAS ESTÁTICAS
        Son colecciones datos ordenados secuencialmente 
         - Listas: Coleccion donde cada elemento tiene una posición definida
         - Pilas/Stacks: LIFO, los elementos se apilan y desapilan 
         - Colas/Queue: FIFO, los elementos entran por un lado y salen por otro*/
        Stack<Integer> pila = new Stack<>();
        pila.push(10); //Inserta elemento
        pila.push(20);
        pila.push(30);
        System.out.println("Pila:"+pila);
        System.out.println(" pop! "+pila.pop()); //Saca ultimo elememnto
        
        
        /*ESTRUCTURAS DINÁMICAS
        Cambian de tamaño de forma dinámica
         - Linked List: Cada nodo tiene datos y una referencia al siguiente
         - Sets y Maps: No tienen posiciones secuenciales fijas */
        LinkedList<String> lista = new LinkedList<>();
        lista.add("Elemento 1");
        lista.add("Elemento 2");
        lista.add("Elemento 3");
        System.out.println("Lista: "+lista);
        
    }
    
    //MÉTODOS
    double num2 = 4.5;
    double num1 = 5.5;
    //Declaración: modificadorAcceso(opcional) + tipoDato + nombre + () + {}
    public void sumar(){
    double suma;
    suma = num1 + num2;
        System.out.println("La suma es: "+suma);
    }
}
