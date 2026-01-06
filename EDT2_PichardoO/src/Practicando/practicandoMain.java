package Practicando;
/**
 * @author glosa
 */
public class practicandoMain {


    public static int multiplos3(int limite){
        if (limite==3) return 3;
        if(limite%3==0)
        return limite + multiplos3(limite-3);
        else return 0;
        }
    
    public static void main(String[] args) {
        int lim =15;
        System.out.println("Limite: "+lim);
        System.out.println("Suma: "+multiplos3(lim));
        
    }
    
}
