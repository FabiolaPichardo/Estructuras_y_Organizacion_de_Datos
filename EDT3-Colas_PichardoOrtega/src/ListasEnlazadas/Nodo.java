package ListasEnlazadas;

public class Nodo {
   private Object info;
   private Nodo sig;
   private Nodo ant;

    public Nodo(Object info) {
        this.info = info;
        sig=ant=null;
    }

    public Object getInfo() {return info;}
    
    public void setInfo(Object info) {this.info = info;}
    
    public Nodo getSig() {return sig;}
    
    public void setSig(Nodo sig) {this.sig = sig;}
    
    public Nodo getAnt() {return ant;}
    
    public void setAnt(Nodo ant) {this.ant = ant;}
}