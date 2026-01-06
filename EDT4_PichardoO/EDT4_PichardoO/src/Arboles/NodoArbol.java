package Arboles;

public class NodoArbol {
    private int info;
    private NodoArbol izq, der;
 
    public NodoArbol(int info) {
        this.info = info;
        izq = der = null;
    }
 
    public int getInfo() {return info; }
 
    public void setInfo(int info) {this.info = info;}
 
    public NodoArbol getIzq() {return izq;}
 
    public void setIzq(NodoArbol izq) {this.izq = izq;}
 
    public NodoArbol getDer() {return der;}
 
    public void setDer(NodoArbol der) {this.der = der;}
    
    /**public boolean hoja(){
        return (der==null && izq==null);
    }**/
}