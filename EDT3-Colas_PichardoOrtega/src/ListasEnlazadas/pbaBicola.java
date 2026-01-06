package ListasEnlazadas;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class pbaBicola {

    //1. REGISTRO DEL STAFF
    public void registro(BufferedReader br, BicolaER st) throws IOException {
        String ctrl = "", nom = "", ape = "";
        int car = 0, sem = 0;

        do {
            System.out.println("Datos:");
            System.out.print("- Num. Control (o S para salir): ");
            ctrl = br.readLine();

            if (!ctrl.equalsIgnoreCase("s")) {
                System.out.print("- Nombre: ");
                nom = br.readLine();
                System.out.print("- Apellidos: ");
                ape = br.readLine();
                System.out.print("- Carrera: ");
                car = Integer.parseInt(br.readLine());
                System.out.print("- Semestre: ");
                sem = Integer.parseInt(br.readLine());
                AlumnoST obA = new AlumnoST(ctrl, nom, ape, car, sem);
                Nodo nodo = new Nodo(obA);
                st.insertFin(nodo);
            }
        } while (!ctrl.equalsIgnoreCase("s"));
        System.out.println();
    }

    //2. LLENAR LAS CARTERAS
    public void llenarCarteras(BicolaER staff, BicolaER[] carteras, BicolaER listaApoyo) {
        int i = 0;
        int[] contadores = {0, 0, 0, 0};
        int[] limites = {1, 2, 1, 2};      // Limites correctos para cada cartera

        //Mientras haya alumnos en el staff
        while (!staff.empty()) {
            //Nodo alumno = staff.removeFrente(); //Extraemos el primer alumno del staff
            
            //Si la cartera actual no se ha llenado, insertar alumno
            if (contadores[i] < limites[i]) {
                Nodo alumno = staff.removeFrente();
                carteras[i].insertFin(alumno);
                contadores[i]++;
                i = (i + 1) % 4;
            }
            if (contadores[0] == limites[0] && contadores[1] == limites[1] &&
                contadores[2] == limites[2] && contadores[3] == limites[3]) {
                Nodo alumno = staff.removeFrente();
                listaApoyo.insertFin(alumno);
            }
            else{ i = (i + 1) % 4; }
        }
        System.out.println("Completado!");
        System.out.println();
    }

    //DESPLEGAR (PARA 3 Y 4)
    public void desplegar(BicolaER bic){
        Nodo aux = bic.getFrente();
        while(aux !=null){
            AlumnoST alumno = (AlumnoST) aux.getInfo();
            System.out.println( alumno.getNombre() + " " + alumno.getApellidos());
            aux = aux.getAnt();   //Avanza hacia atras
        }
        System.out.println();
    }
    //3. DESPLEGAR CARTERAS
    public void desplegarCarteras(BicolaER[] carteras) {
        for (int i = 0; i < carteras.length; i++) {
            System.out.println("Cartera " + (i + 1) + ":");
            desplegar(carteras[i]);
        }
    }
    //4. DESSPLEGAR LISTA DE APOYO
    public void desplegarApoyo(BicolaER apoyo) {
        System.out.println("Lista de Apoyo:");
        if(apoyo.empty()){
            System.out.println("- Vacia");
        }
        desplegar(apoyo);
    }

    public static void main(String[] args) throws IOException{
        pbaBicola objBicola = new pbaBicola();
        
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int op = 0;
        BicolaER staff = new BicolaER();
        BicolaER c[]= new BicolaER[4]; //Arreglo de las 4 carteras
        for (int i = 0; i < c.length; i++) {  //En cada posicion crear cada cartera
            c[i]= new BicolaER();
        }
        BicolaER apoyo = new BicolaER();
        
        do{
        System.out.println("======== MENU DE OPCIONES ========");
            System.out.println("1. Registro de Staff");
            System.out.println("2. Asignacion a carteras");
            System.out.println("3. Desplegar listas de carteras");
            System.out.println("4. Desplegar lista de apoyo");
            System.out.println("5. Salir");
            System.out.println("-----------------------------------");
            System.out.print(">> Elige una opcion: ");
            op = Integer.parseInt(br.readLine());
            System.out.println();
            
            switch(op){
                case 1:
                    objBicola.registro(br, staff);
                    break;

                case 2:
                    objBicola.llenarCarteras(staff, c, apoyo);
                    break;

                case 3:
                    objBicola.desplegarCarteras(c);
                    System.out.println();
                    break;

                case 4:
                    objBicola.desplegarApoyo(apoyo);
                    System.out.println();
                    break;
                    
                case 5: 
                    System.out.println("Saliendo...");
                    break;
                    
                default:
                    System.out.println("Opcion no valida");
                    System.out.println();
                break;
            }
        } while(op!=5);
        br.close();
    }  
}