package ColaPrioridad;
import ListasEnlazadas.AlumnoST;
import ListasEnlazadas.Nodo;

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
            while(aux != null && ((AlumnoST) nodo.getInfo()).getSemestre() >= ((AlumnoST) aux.getInfo()).getSemestre()){
                 aux=aux.getSig(); //Avanzar al nodo anterior
            }
            //insertar al final
            if(aux==null){
                fin.setAnt(nodo);
                nodo.setAnt(fin);
                fin=nodo;}
            //insertar al frente
            else{
                if(aux==frente){
                    //Queda como frente
                    nodo.setAnt(aux);
                    aux.setSig(nodo);
                    frente=nodo; }
                else{                 
                    //Queda en medio
                    nodo.setAnt(aux);
                    nodo.setSig(aux.getSig());
                    aux.getSig().setAnt(nodo);
                    aux.setSig(nodo); }
            }
        }
    }
    public Nodo remove(){
        /** Eliminar en medio
        aux.getAnt().setSig(aux.getSig());
        aux.getSig().setAnt(aux.getAnt()); */
        
        if (empty()){ return null;}
        Nodo aux=frente;
        if (frente == fin) { frente = fin = null;  //si solo hay un nodo en la cola, esta se vacía
        }
        else {
           frente = frente.getAnt(); // Avanzar al anterior
           frente.setSig(null); // Desconectar el nodo removido   
        }
        aux.setAnt(null);
        return aux;
    }
}