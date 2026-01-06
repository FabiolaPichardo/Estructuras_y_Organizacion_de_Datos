package MetodosOrdenacion;

//COLA CIRCULAR
public class Cola {
    private int frente, fin;
    private Object c[];

    public Cola(int tam) {
     frente=fin=-1;
     c=new Object[tam];
    }

    //OPERACIONES
    public boolean empty(){
        if (frente==-1 && fin==-1) return true;
        return false;
    }
    
    public void insertQ(Object dato){
        if(empty()) frente=fin=0;
        else if(fin==c.length-1) fin=0;
        else fin++;
        c[fin]=dato;
    }
    
    public Object removeQ(){
        Object dato=c[frente];
        if(fin==frente) fin=frente=-1;
        else if(frente==c.length-1) frente=0;
        else frente++;
        return dato;
    }
    
    public boolean full(){
        if((fin==c.length-1 && frente==0)||(fin+1==frente)) return true;
        return false; }

    
    public int getFrente() {return frente;}
    
    public void setFrente(int frente) {this.frente = frente;}
    
    public int getFin() {return fin; }
    
    public void setFin(int fin) { this.fin = fin;}
    
    public Object[] getC() {return c;}
    
    public void setC(Object[] c) {this.c = c;}
}