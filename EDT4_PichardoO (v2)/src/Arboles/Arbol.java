package Arboles;

import Colas.Cola;

public class Arbol {

    protected NodoArbol raiz;

    public Arbol() {
        raiz = null;
    }

    //*********************************** OPERACIONES ************************************
    public boolean empty() {
        //si no hay raiz el arbol no ha crecido
        if (raiz == null) {
            return true;
        }
        return false;
    }

    public void insert(NodoArbol nodo) {
        //si no hay raíz, siembro mi arbol
        if (empty()) {
            raiz = nodo;
            System.out.println("  " + nodo.getInfo() + " se inserta como raiz");
        } //si no, tomo mi raiz como referencia para insertar
        else {
            NodoArbol aux = raiz;
            do {
                if (nodo.getInfo() < aux.getInfo()) {  //Si el nodo a insertar es menor a la raiz
                    if (aux.getIzq() == null) {
                        aux.setIzq(nodo);  //la raiz no tiene lado izquierdo
                        System.out.println("  " + nodo.getInfo() + " se inserta por izq de " + aux.getInfo());
                        //break; //salir de la inserción
                    } else {
                        aux = aux.getIzq(); //entonces el padre/raiz (para el nodo a insertar) va a ser el izquierdo de la raiz                     
                    }
                } else {  //Si el nodo a insertar es mayor a la raiz
                    if (aux.getDer() == null) {
                        aux.setDer(nodo);
                        System.out.println("  " + nodo.getInfo() + " se inserta por der de " + aux.getInfo());
                        //break; //salir de la inserción
                    } else {
                        aux = aux.getDer();
                    }
                }
            } while (aux.getDer() != nodo && aux.getIzq() != nodo);
        }
    }

    public Referencias buscar(int dato) {
        NodoArbol aux = raiz;
        NodoArbol padre = raiz;

        while (aux != null && aux.getInfo() != dato) {
            padre = aux;
            if (dato < aux.getInfo()) {
                aux = aux.getIzq();
            } else {
                aux = aux.getDer();
            }
        }

        Referencias ob = new Referencias(padre, aux);
        return ob;
    }

    public NodoArbol removeHoja(NodoArbol aux, NodoArbol padre) {
        //SI ES LA RAIZ
        if (aux == padre) { raiz = null; } 
        //SI ES UN HIJO
        else {
            if (padre.getIzq() == aux) { padre.setIzq(null); } //si es una hoja izq
            else { padre.setDer(null); }  //si es una hoja derecha
        }
        return aux;
    }

    public NodoArbol removeUnHijo(NodoArbol aux, NodoArbol padre) {
        //SI ES LA RAIZ
        if (aux == padre) { 
            if (aux.getIzq() == null) { raiz = aux.getDer(); } //Si no tiene hijo izq, lo reemplaza el der
            else { raiz = aux.getDer(); }   //Si no tiene hijo der, lo reemplaza el izq           
        }
        //SI ES UN HIJO   
       else {  
            //Si ese hijo es HIJO IZQUIERDO
            if (aux == padre.getIzq()) {
                if (aux.getIzq() == null) { padre.setIzq(aux.getDer()); } //si no tiene hijo izq, lo reemplaza el derecho                   
                else { padre.setIzq(aux.getIzq()); } //Si no tiene hijo der, lo reemplaza el izquierdo                
            } 
            //SI ESE HIJO ES HIJO DERECHO
            else {
                if (aux.getIzq() == null) { padre.setDer(aux.getDer()); } //Si no tiene hijo izq, lo reemplaza el derecho
                else { padre.setDer(aux.getIzq()); }    //Si no tiene hijo der, lo reemplaza el izquierdo                   
            }
        }
        return aux;
    }

    public NodoArbol removeDosHijos(NodoArbol aux, NodoArbol padre) {

        //CASO ESPECIAL: CUANDO EL HIJO DERECHO NO TIENE HIJO IZQUIERDO
        if (aux.getDer().getIzq() == null) { 
            //Paso 1: Reorganización, enlace al padre
            aux.getDer().setIzq(aux.getIzq());  //Al hijo der le doy como hijo izq el izq del aux
            
            // Paso 2: Actualizar referencias del padre
            if (padre == aux) { raiz = aux.getDer(); }    //Si es la RAIZ            
            else if (aux == padre.getIzq()) { 
                   padre.setIzq(aux.getDer()); }    //Si es hijo izq, doy como hijo Izq a su padre, al hijo Der
            else { padre.setDer(aux.getDer()); }    //Si es hijo der, doy como hijo Der a su padre, al hijo Der
        } 
        
        //CASO GENERAL: EL HIJO DERECHO TIENE HIJO IZQUIERDO
        else {
            // Buscar el sucesor inorden (menor de los mayores) el más a la izquierda del derecho
            NodoArbol aux2 = aux.getDer();  //hijo derecho
            NodoArbol padre2 = aux2;

            while (aux2.getIzq() != null) { //mientras hijo der(aux2) tenga hijo izq
                padre2 = aux2;
                aux2 = aux2.getIzq();  //aux2 cambia su valor al de su hijo Izq
            }
            
            // Desconectar el sucesor de su padre
            padre2.setIzq(aux2.getDer());   //pade2 recibe como hijo Izq al Der de aux2
            // Reemplazar el nodo a eliminar
            aux2.setIzq(aux.getIzq());
            aux2.setDer(aux.getDer());

            // Actualizar enlaces con el padre original
            if (padre == aux) { raiz = aux2; } 
            else if (aux == padre.getIzq()) { padre.setIzq(aux2); } 
            else { padre.setDer(aux2); }
        }
        return aux;
    }

    public NodoArbol RemoveDer(NodoArbol aux, NodoArbol padre) {
        //SI ES LA RAIZ DEL ARBOL
        if (aux == padre) {
            if (aux.getIzq() != null) { raiz = aux.getIzq(); } //Elimina por la izquierda
            else { raiz = aux.getDer(); }    //Si la raiz no tiene izq le pongo su der        
        } 
        
        //SI ES UN HIJO DE LA RAIZ
        else {
            //SI ES HIJO IZQUIERDO
            if (aux == padre.getIzq()) {
                if (aux.getIzq() != null) { padre.setIzq(aux.getIzq()); } //El hijo tiene hijo izquierdo
                else { padre.setIzq(aux.getDer()); }  //El hijo tiene hijo derecho
            }
            //SI ES HIJO DERECHO
            if (aux == padre.getDer()) {
                if (aux.getDer() != null) { padre.setDer(aux.getDer()); } //El hijo tiene hijo derecho
                else { padre.setDer(aux.getIzq()); }  //El hijo tiene hijo izquierdo  
            }
        }
        return aux;
    }

    public NodoArbol remove(int dato) {
        Referencias ob = buscar(dato);
        NodoArbol aux = ob.getHijo();
        NodoArbol padre = ob.getPadre();

        if (aux == null) { return null; } // El nodo no existe
        
        //HOJA
        if (aux.getIzq() == null && aux.getDer() == null) { return removeHoja(aux, padre);
        } 
        //UN HIJO
        else if (aux.getIzq() == null || aux.getDer() == null) { return removeUnHijo(aux, padre);
        } 
        //DOS HIJOS
        else { removeDosHijos(aux, padre); }
        return aux;
    }

    //   RECORRIDOS DEL ARBOL POR PROFUNDIDAD
    public static void preOrden(NodoArbol nodo) {  //Recibo un nodo
        if (nodo != null) {                        //El nodo existe
            System.out.print(nodo.getInfo() + " ");  //Pongo raíz
            preOrden(nodo.getIzq());   //Pongo su izquierdo         
            preOrden(nodo.getDer());   //Pongo su derecho
        }
    }

    public static void inOrden(NodoArbol nodo) {  //De menor a mayor
        if (nodo != null) {  //si el nodo existe
            inOrden(nodo.getIzq());
            System.out.print(nodo.getInfo() + " ");
            inOrden(nodo.getDer());
        }
    }

    public static void postOrden(NodoArbol nodo) {  //De menor a mayor
        if (nodo != null) {
            postOrden(nodo.getIzq());
            postOrden(nodo.getDer());
            System.out.print(nodo.getInfo() + " ");
        }
    }

    public int contarNodos(NodoArbol nodo, int c) {
        if (nodo != null) {
            c++;
            c = contarNodos(nodo.getIzq(), c);
            c = contarNodos(nodo.getDer(), c);
        }
        return c;
    }

    //  RECORRIDO DEL ARBOL POR ANCHURA  
    public void recorridoAnchura() {
        if (raiz == null) { return; }

        int t = contarNodos(raiz, 0);
        Cola cola = new Cola(t);
        cola.insertQ(raiz);   //insertar solo la raíz al principio

        while (!cola.empty()) {
            NodoArbol aux = (NodoArbol) cola.removeQ();
            System.out.print(aux.getInfo() + " ");

            if (aux.getIzq() != null) { cola.insertQ(aux.getIzq()); }
            if (aux.getDer() != null) { cola.insertQ(aux.getDer()); }
        }
    }

    // CONTAR LOS NUMEROS PARES DEL ARBOL
    public int contarPares(NodoArbol nodo, int p) {
        if (nodo != null) {
            if (nodo.getInfo() % 2 == 0) {
                p++;  //solo incrementamos si es par
            }
            //sigue recorriendo
            p = contarPares(nodo.getIzq(), p);
            p = contarPares(nodo.getDer(), p);
        }
        return p;
    }

    public NodoArbol getRaiz() { return raiz; }

    public void setRaiz(NodoArbol raiz) { this.raiz = raiz; }

     //**************************************************************************    
// Calcular altura del árbol
 
    public int altura(NodoArbol nodo) {
    if (nodo == null) {
        return 0;
    }
    
    int alturaIzq = altura(nodo.getIzq());
    int alturaDer = altura(nodo.getDer());
    
    // Encontramos el máximo manualmente
    if (alturaIzq > alturaDer) {
        return 1 + alturaIzq;
    } else {
        return 1 + alturaDer;
    }
}

// Verificar si es hoja
    public boolean esHoja(NodoArbol nodo) {
        return nodo != null && nodo.getIzq() == null && nodo.getDer() == null;
    }

// Encontrar el nodo mínimo (útil para eliminación)
    public NodoArbol encontrarMin(NodoArbol nodo) {
        while (nodo.getIzq() != null) {
            nodo = nodo.getIzq();
        }
        return nodo;
    }

// Verificar si el árbol es balanceado (AVL)
    public boolean esBalanceado(NodoArbol nodo) {
    if (nodo == null) {
        return true;
    }
    
    int alturaIzq = altura(nodo.getIzq());
    int alturaDer = altura(nodo.getDer());
    
    // Calculamos la diferencia absoluta manualmente
    int difAltura;
    if (alturaIzq > alturaDer) {
        difAltura = alturaIzq - alturaDer;
    } else {
        difAltura = alturaDer - alturaIzq;
    }
    
    return difAltura <= 1 && esBalanceado(nodo.getIzq()) && esBalanceado(nodo.getDer());
}

    /**
     * public void postOrdenIterativo(NodoArbol raiz) { if (raiz == null)
     * return;
     *
     * Stack<NodoArbol> pila1 = new Stack<>(); Stack<NodoArbol> pila2 = new
     * Stack<>(); pila1.push(raiz);
     *
     * while (!pila1.isEmpty()) { NodoArbol nodo = pila1.pop();
     * pila2.push(nodo);
     *
     * if (nodo.getIzq() != null) pila1.push(nodo.getIzq()); if (nodo.getDer()
     * != null) pila1.push(nodo.getDer()); }
     *
     * while (!pila2.isEmpty()) { System.out.print(pila2.pop().getInfo() + " ");
     * } }
    *
     */
}