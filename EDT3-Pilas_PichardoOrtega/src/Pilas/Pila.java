package Pilas;

public class Pila {
    private int tope;
    private Object p[];

    //primeramente, el constructor inicializa el tope en -1 y crea la pila de t longitud   
    public Pila(int t) {
       tope= -1;
       p= new Object[t];   
    } 
    
    //OPERACIONES
    public void push(Object dato){
        tope++; //para insertar primero incremdentas el tope y luego le isertas el dato ahí
        p[tope]=dato;
    }   
    public Object pop(){
        Object dato=p[tope--]; //al eliminar decrementa el tope, y retorna el tope eliminado 
        return dato;
    }
    public boolean empty(){ //la pila esta vacia cuando el tope es -1
        if(tope==-1) return true;
        return false;
    }
    public boolean full(){
        if(tope==p.length-1) return true; //la pila está llena cuando el tope esta en el length-1
        return false;
    }
    public Object stacktop(){
        //return p[tope];
        Object dato=pop(); //elimina el dato...
        push(dato); //...pero en seguida re-inserta su mismo valor...
        return dato; //...y retorna el pop
    }
    
    public Object[] getP() {return p;}
    public void setP(Object[] p) {this.p = p;}    
}