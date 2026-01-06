package edt3.PoyE13;

public class PilaVentas {
    //DECLARACION DE ATRIBUTOS
    private int tope;
    private Object pila[];  

    //CONSTRUCTOR
    public PilaVentas(int parametro) {
        tope = -1;
        //CREAR EL ARREGLO (ESTATICA):
        pila = new Object [parametro];
    }
   
    //METODOS DE LA PILA:
    //PUSH - GUARDAR
    public void Push (Object dato){ //RECIBIMOS EL DATO QUE SE VA A GUARDAR EN LA PILA
        tope++;
        pila[tope] = dato;
    }
    
    //POP - SACAR O ELIMINAR
    public Object Pop (){           //NO HAY PARAMETROS YA QUE SALE EL ULTIMO
        Object dato = pila[tope--]; 
    //SE GUARDA EN UNA VARIABLE Y DESPUES DECREMENTO EL TOPE
        return dato;
    }
    
    //EMPTY - VACIA
    public boolean Empty (){
        if (tope == -1) 
            return true;
        return false;
    }
    
    //FULL - LLENA
    public boolean Full (){
        if (tope == pila.length-1) 
            return true;
        return false;
    }
    
    //STACKTOP - ELIMINACION PERO SIN SACARLO SOLO ES CONSULTA.
    public Object StackTop(){
        //USO DE METODOS PUSH Y POP:
        Object dato = Pop();    //USO DE METODO POP PARA SACAR UN DATO
        Push(dato);             //GUARDAR EL DATO DE NUEVO PARA NO PERDERLO
        return dato;
    }
    
    public void MostrarStack (){
        for (int i = 0; i < pila.length; i++) {
            System.out.print("["+pila[i]+"]  ");
        }     
    }
    
    //GETTERS AND SETTERS
    public Object[] getPila() {return pila;}
    
    public int getTope() {return tope;}

    public void setTope(int tope) {this.tope = tope;}
}