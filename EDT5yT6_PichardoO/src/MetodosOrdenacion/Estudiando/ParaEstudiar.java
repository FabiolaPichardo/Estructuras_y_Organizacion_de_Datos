
package MetodosOrdenacion.Estudiando;

/**
 *
 * @author glosa
 */
public class ParaEstudiar {

    public static void Burbuja(int[] A){
        for (int i = 0; i < A.length-1; i++) {
            for (int j = 0; j < A.length-1; j++) {
                if(A[j] > A[j+1]){
                    int aux = A[j];
                    A[j] = A[j+1];
                    A[j+1] = aux;
                }
            }
        }
        System.out.println("Burbuja");
    }
    
    public static void BusBinaria(int[] A, int bus){
        int inicio = 0;
        int fin = A.length-1;
        int centro = A.length/2;
        
        while(bus!=A[centro]){
            if (true) {
                
            }else{}
            c
                    if (true) {
                r
            }
        }
        sou             
    }
    
    public static void main(String[] args) {
        // TODO code application logic here
    }
    
}
