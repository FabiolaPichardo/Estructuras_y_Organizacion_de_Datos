package edt3.PoyE13;

public class Bicola {
    private Nodo frente,fin;

    //OPERACIONES
    public boolean empty(){ //Validar si está vació
        if(frente==null && fin==null) return true;
        return false;
    }
    public void insertFin(Nodo nuevo){
        if(empty())frente=fin=nuevo;
        else {
            nuevo.setSig(fin); //cambio 1
            fin.setAnt(nuevo); //cambio 2
            fin=nuevo; //cambio 3
        }
    }
    public Nodo removeFrente(){
        Nodo tem=frente;
        if(frente==fin) frente=fin=null;
        else {
            frente=frente.getAnt();
            frente.setSig(null);
        }
        return tem;
    }
    public Nodo removeFin(){
        Nodo tem=fin;
        if(frente==fin) frente=fin=null;
        else{
            fin=fin.getSig();
            fin.setAnt(null);
        }
        return tem;
    }

    public Nodo getFrente() {return frente;}

    public void setFrente(Nodo frente) {this.frente = frente;}

    public Nodo getFin() {return fin;}

    public void setFin(Nodo fin) {this.fin = fin;}

}
