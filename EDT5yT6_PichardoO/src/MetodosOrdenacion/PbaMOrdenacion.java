package MetodosOrdenacion;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Random;

public class PbaMOrdenacion {

    static int[] arreglo = new int[30];
    static boolean arrLleno = false;
    
       
    //1. LLENAR EL ARREGLO CON 30 NUMEROS ALEATORIOS DE 3 CIFRAS
    public static void llenarArreglo(){
        Random random = new Random();
        for (int i = 0; i < arreglo.length; i++) {
            arreglo[i] = random.nextInt(900) + 100;
        }
        arrLleno = true;
        System.out.println(">> Arreglo lleno ");
    }
    
    
    //2. DESPLEGAR ARREGLO
    public static void desplegarArr(){
        if(!arrLleno){ System.out.println(">> Arreglo vacio"); }
        else{
            System.out.println(">> Contenido del arreglo: ");
            for (int i = 0; i < arreglo.length; i++) {
                System.out.print(arreglo[i] + " " );
                //Para darle orden: Saltar cada 10 numeros
                if((i + 1) % 10 == 0) System.out.println();
            }
        }
    }
    
    // **************************** METODOS DE ORDENACION INTERNA ********************************
    
    //3. METODO BURBUJA
    public static void burbuja(){
        if (!arrLleno){ System.out.println(">> Arreglo vacio"); }
        else{          
            int n = arreglo.length;
            for(int i = 0; i < n-1; i++){
                for(int j = 0; j < n-i; j++ ){
                    
                    if(arreglo[j] > arreglo[j+1]){
                        //Intercambio elementos
                        int aux = arreglo[j];
                        arreglo[j] = arreglo[j + 1];
                        arreglo[j + 1] = aux;
                    }
                }
            } 
            System.out.println(">> Ordenado con metodo Burbuja");
        }
    }
    
       
    //4. METODO QUICKSORT (es recursivo)   
    public static void QSort(int ini, int fin, int A[]){    
        int centro = (ini + fin)/2;   //Ubicamos el centro del arreglo
        int pivote = A[centro];       //Asignamos al centro como 'pivote'
        
        //Inicializamos los índices de cada extremo del arreglo
        int i = ini;
        int j = fin;
        
        do{
            while(A[i] < pivote){ i++; }   //'i' avanza hasta que un elemento sea mayor o igual al pivote
            while(A[j] > pivote){ j--; }   //'j' retrocede hasta que un elemento sea menor o igual al pivote
           
            //Si 'i' NO se ha cruzado con 'j', intercambia los elementos
            if(i <= j){ 
                //Intercambio elementos
                int aux = A[i];
                A[i] = A[j];
                A[j] = aux;
                //Se mueven los índices al centro
                i++;
                j--;
            }  
        } while(i <= j);   //Repetimos mientras NO se crucen los índices
        
        //Llamadas recursivas
        if(ini < j) QSort(ini, j, A);   //ordenar sublista izquierda
        if(i < fin) QSort(i, fin, A);   //ordenar sublista derecha   
    }
    
    
    
    //5. METODO RADIX
     public void Radix(int[] A) {        
        if(!arrLleno){ System.out.println(">> Arreglo vacio"); }
        
        else{
            //1. Crear arreglo de 10 colas (0 a 9) y le ponemos una cola en cada posicion
            Cola[] arrColas = new Cola[10];
            for (int i = 0; i < 10; i++) { arrColas[i] = new Cola(A.length); }

            //2. Calcular cuantas distribuciones haremos
            /* 567
            1° vuelta = 567/10 =56
            2° vuelta = 56/10 = 5
            3° vuelta = 6/10 = 0
            contador = 3 */
        
            int mayor = A[0];
            for (int i = 1; i < A.length; i++) {
                if (A[i] > mayor) { mayor = A[i]; }
            }

            int contador = 0;
            while (mayor > 0) {
                mayor = mayor / 10;
                contador++;
            }

            //3. Ciclo para cada dígito
             for (int d = 1; d <= contador; d++) {
                
                for (int i = 0; i < A.length; i++) {
                    int posicionCola = calcularDig(A[i], d);
                    arrColas[posicionCola].insertQ(A[i]);
                }

                int indice = 0;
                for (int j = 0; j < 10; j++) {
                    while (!arrColas[j].empty()) {
                        A[indice++] = (int)arrColas[j].removeQ();
                    }
                }
            }
             
            System.out.println(">> Ordenado con metodo Radix");
        }
    }

    public int calcularDig(int dato, int posicion) {        
        for (int i = 1; i < posicion; i++) {
            dato = dato / 10;
        }
        return dato % 10;
    }
    

    //**************************** METOOS DE BÚSQUEDA ************************************
    //6. BUSQUEDA BINARIA
    public static void busquedaBin(int[] A, int bus){       
        int centro = A.length/2;     
        int inicio = 0;
        int fin = A.length - 1;

        while(A[centro]!= bus){           
            //Cuando el que busco es menor al centro
            if (bus < A[centro]) { fin = centro-1; } //actualizar el fin                          
            //Cuando el que busco es mayor al centro
            else { inicio = centro + 1; }  
            
            centro = (inicio + fin) /2;  //actualizar centro
            
            //Cuando ya se recorrio todo el arreglo y no lo encuentra
            if (inicio > fin) {
            System.out.println(" - No encontrado");
            return;
            }
        }              
        System.out.println(" - Encontrado en la posicion " + centro + " del arreglo ordenado");
    }
    
    //7. MITAD DE CUADRADO
    public int mitadCuadrado(int digito){
              
        /*  1. elevar numero al cuadrado
        2. Quitar la misma cantidad de numeros a la izquierda y derecha
        3. lo que quede es la clave */
        
        /* 999*999 = 998001, lo maximo son 6 digitos
           100*100 = 10000,  lo minimo son 5 digitos        
        Quito 2 y 2(o sea 4)*/
        
        int cuadrado = digito*digito;   //Elevo al cuadrado
        String cadCuadrado = String.valueOf(cuadrado);   //lo hago cadena
       
        int arreglo[] = new int [cadCuadrado.length()];  
        for (int i = 0; i < arreglo.length; i++) {  
            arreglo[i] = cadCuadrado.charAt(i);  //pongo la cadena en un arreglo 
        }
        
        int tam = arreglo.length; 
        int centro = tam / 2;    
        String clave = null;
        
        if (tam % 2 == 0){ 
            //int centroAux = centro - 1; 
            clave = cadCuadrado.substring(centro-1, centro+1);
            /*clave = arreglo[centro-1]+arreglo[centro]*/
        }
        else{  clave = cadCuadrado.substring(centro); }
        //String digitosCentrales = strCuadrado.substring(Math.max(0, mitad - 1), Math.min(strCuadrado.length(), mitad + 1));
        return Integer.parseInt(clave);
    }

    
    
    
    public static void main(String[] args) throws IOException {
        
        BufferedReader leer = new BufferedReader(new InputStreamReader(System.in));
        PbaMOrdenacion obj = new PbaMOrdenacion();
        
        int op = 0;
        
        do{
            System.out.println("");
            System.out.println("========================================");
            System.out.println("========== MENU DE METODOS DE =========|");
            System.out.println("|        ORDENAMIENTO Y BUSQUEDA       |");
            System.out.println("| 1. Llenar arreglo de 30 numeros      |");
            System.out.println("| 2. Desplegar arreglo                 |");          
            System.out.println("| 3. Burbuja                           |");
            System.out.println("| 4. QuickSort                         |");
            System.out.println("| 5. Radix                             |");
            System.out.println("| 6. Busqueda Binaria                  |");
            System.out.println("| 7. Hash (Mitad de cuadrado)          |");
            System.out.println("| 8. Hash (Plegamiento)                |");
            System.out.println("| 99. Salir                            |");
            System.out.println("========================================");
            
            try{
                System.out.print("ELIGE UNA OPCION: ");
                op = Integer.parseInt(leer.readLine());
            }
            catch (NumberFormatException e){ 
                //System.out.print("ERROR: ");
                op = 0;
            }
            System.out.println("");
            
            switch (op){
                
                case 1:
                    llenarArreglo();
                    System.out.println();
                    break;
                    
                case 2:
                    desplegarArr();
                    System.out.println();
                    break;
                    
                case 3:
                    burbuja();
                    System.out.println();
                    break;
                    
                case 4:
                    if (!arrLleno){ 
                        System.out.println(">> Arreglo vacio");
                    } 
                    else{
                        QSort(0, arreglo.length-1, arreglo);
                        System.out.println(">> Ordenado con metodo QuickSort");
                    }
                    System.out.println();
                    break;
                    
                case 5:                    
                    obj.Radix(arreglo);                  
                    System.out.println();
                    break;
                    
                case 6:
                    if(!arrLleno){ 
                        System.out.println(">> Arreglo vacio");                      
                    }
                    else{  
                        QSort(0, arreglo.length-1, arreglo);
                        System.out.print(">> Numero que buscas: ");
                        int bus = Integer.parseInt(leer.readLine());  
                        busquedaBin(arreglo, bus);
                    }
                    System.out.println();
                    break;
                    
                case 7:
                    System.out.println(">> HASH Mitad de cuadrado");
                    System.out.print("Ingresa un numero: ");
                    int num = Integer.parseInt(leer.readLine()); 
                    int clave = obj.mitadCuadrado(num);
                    System.out.println(" - La clave es: "+clave);
                    System.out.println();
                    break;
                    
                case 8:
                    System.out.println(">>");
                    break;
                    
                case 99:
                    System.out.println("SALIENDO...");
                    System.out.println();
                    break;
                    
                default:
                    System.out.println("ERROR: OPCION NO VALIDA");
                    System.out.println();
                    break;
            }       
        }while( op !=99 );
    }      
}