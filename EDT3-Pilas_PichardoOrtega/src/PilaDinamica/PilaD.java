package PilaDinamica;

public class PilaD {
    private NodoS tope;
    
    //OPERACIONES
    public boolean empty(){
        if(tope==null) return true;
        return false;
    }    
    public void push(NodoS nodo){
        if(empty()) tope=nodo;
        else {
            nodo.setSig(tope);
            tope = nodo;
        }
    }   
    public NodoS pop(){
        NodoS aux = tope;
        tope = tope.getSig();
        return aux;
    }    
    public NodoS stacktop(){
        return tope;
    }
}