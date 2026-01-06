package Arboles;

public class Referencias {

    private NodoArbol Padre, Hijo;

    public Referencias(NodoArbol Padre, NodoArbol Hijo) {
        this.Padre = Padre;
        this.Hijo = Hijo;
    }

    public NodoArbol getPadre() {return Padre;}
    
    public void setPadre(NodoArbol Padre) {this.Padre = Padre;}
    
    public NodoArbol getHijo() {return Hijo;}
    
    public void setHijo(NodoArbol Hijo) {this.Hijo = Hijo;}

    /**String getInfo() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }**/
}