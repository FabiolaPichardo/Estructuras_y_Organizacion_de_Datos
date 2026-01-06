package PilaDinamica;

public class NodoS {
    private Object info;
    private NodoS sig;
    
    public NodoS(Object info){
        this.info = info;
        sig = null;
    }

    public Object getInfo() {return info;}
    public void setInfo(Object info) {this.info = info;}
    public NodoS getSig() {return sig;}
    public void setSig(NodoS sig) {this.sig = sig;}   
}