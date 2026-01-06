package UsoArreglosDinamicos;
import java.util.ArrayList;

public class UsoArreglosDinamicos {
    public static void main(String[] args){
    
    /*ARRAYLIST
    Agrupa elementos como un arreglo. No manipula datos primitivos.
    Permite acceder, insertar o borrar elementos a partir del índice en cualquier posición*/
    
    //Creacion del objeto
    ArrayList<String> Lista = new ArrayList<>();
    //Agregar elementos
    Lista.add("Amarillo");
    Lista.add("Naranja");
    Lista.add("Rosa");
    Lista.add("Morado");       
    Lista.add("Azul");
        //Despliega lista en formato simple
        System.out.println("Contenido: "+Lista);
        System.out.println("Agregando color");
        //Insertar un elemento 
    Lista.add(0,"Blanco");
    Lista.add(6, "Verde");
        System.out.println("Contenido: "+Lista);
    //Obtener cantidad de elementos
        System.out.println("Tamaño: "+Lista.size());
    // Elimina elemento en posicion dada
        System.out.println("Removiendo posicion 6");
        Lista.remove(6);
    //Eliminar un elemento dado
        System.out.println("Removiendo Amarillo");
        Lista.remove("Amarillo");
        System.out.println("Contenido: "+Lista);
    //Devuelve posicion del elemento indicado
    int indice = Lista.indexOf("Azul");
        System.out.println("Posicion de azul: "+indice);
        System.out.println("Posicion de naranja: "+Lista.indexOf("Naranja"));
    //Valida la existencia de un elemento retornando true
    if(Lista.contains("Morado"))
            System.out.println("El color buscado ya existe");
    if(Lista.contains("Magenta"))
            System.out.println("El color buscado existe");
    //Recorrer arreglo dinamico
    for(String colorcito: Lista){
        System.out.println("Recorriendo: "+colorcito);
    }
    //Obtiene el elemento de la posicion indicada en el parametro
        System.out.println("Color 1: "+Lista.get(0));
        System.out.println("Color 2: "+Lista.get(1));
        System.out.println("Color 3: "+Lista.get(2));
        System.out.println("Color 4: "+Lista.get(3));
        System.out.println("Color 5: "+Lista.get(4));
    //Elimina todos los elementos
    Lista.clear();
        System.out.println("Contenido borrado: "+Lista);
    }
}
