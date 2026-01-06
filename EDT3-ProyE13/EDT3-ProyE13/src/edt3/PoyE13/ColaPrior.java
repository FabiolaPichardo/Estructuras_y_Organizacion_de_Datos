package edt3.PoyE13;

public class ColaPrior {
    private Nodo frente, fin;

    public boolean empty(){
        if (frente == null && fin == null) return true;
        return false;
    }

    public void insert(Nodo nodo){
        if (empty()) frente=fin=nodo;  //Si esta vacio, el nodo es el unico elemento
        else {
            Nodo aux=frente;
            //orden por semestre ascendente
            while(aux != null && ((Factura) nodo.getInfo()).getNumFactura() > ((Factura) aux.getInfo()).getNumFactura()){
                aux=aux.getAnt(); //Avanzar al nodo anterior
            }
            //insertar al final
            if(aux==null){
                fin.setAnt(nodo);
                nodo.setSig(fin);
                fin=nodo;
            }
            //insertar al frente
            else{
                if(aux==frente){
                    //Queda como frente
                    nodo.setAnt(aux);
                    aux.setSig(nodo);
                    frente=nodo;
                }
                else{
                    //Queda en medio
                    nodo.setAnt(aux);
                    aux.setSig(nodo);
                    nodo.setSig(aux.getSig());
                    aux.setSig(aux.getSig());
                }
            }
        }
    }
    public Nodo remove(){

        if (empty()) return null;

        Nodo aux=frente;
       
        if (frente == fin) { frente = fin = null; }
        else {
            frente = frente.getAnt(); //el nuevo frente es el nodo anterior al eliminado
            frente.setSig(null);      //el nuevo frente no tiene siguiente
        }
        aux.setSig(null);
        return aux;
    }
    
    public Nodo getFrente() { return frente; }
    public Nodo getFin() {return fin; }   
    public void setFrente(Nodo frente) {this.frente = frente; }
    public void setFin(Nodo fin) {this.fin = fin; }
    
}
