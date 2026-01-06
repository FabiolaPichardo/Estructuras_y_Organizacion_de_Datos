package edt3.PoyE13;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

import static edt3.PoyE13.Lecturas.*;

/**
 * INSTITUTO TECNOLOGICO DE TOLUCA
 * 
 * MATERIA: ESTRUCTURAS Y ORGANIZACIÓN DE DATOS
 * TEMA 3 : PROYECTO POR EQUIPO
 * EQUIPO : 13
 * 
 * ALUMNAS: 
 *        PICHARDO ORTEGA FABIOLA
 *        MORALES HERNANDEZ ZURIZADAI
 * 
 */
public class PBR {

    public static void main(String[] args) throws IOException {
        
        BufferedReader br =  new BufferedReader(new InputStreamReader(System.in));
        ColaPrior cola = new ColaPrior();
        Bicola ventas = new Bicola();

        //Facturas de prueba para el metodo 2 y 5
//        Factura[] facturasPrueba = {
//            new Factura(1, 50.0, 2, "Producto A", 0),
//            new Factura(3, 30.0, 5, "Producto B", 0),
//            new Factura(2, 40.0, 1, "Producto C", 0),
//            new Factura(5, 25.0, 3, "Producto D", 0),
//            new Factura(4, 60.0, 4, "Producto E", 0)
//        };
//        for (Factura factura : facturasPrueba) {
//            factura.calcularImporte(); // Calcular el importe
//            cola.insert(new Nodo(factura)); // Insertar en la cola
//        }
        
        int op = 0;
        
        do {
            System.out.println("=========================================");
            System.out.println("||               MENU                  ||");
            System.out.println("=========================================");
            System.out.println("||  1. AGREGAR FACTURA                 ||");
            System.out.println("||  2. RECIBIR PAGO                    ||");
            System.out.println("||  3. DESPLEGAR LISTADO DE FACTURAS   ||");
            System.out.println("||  4. DESPLEGAR LISTADO DE VENTAS     ||");
            System.out.println("||  5. CAMBIAR PRECIO / CANTIDAD       ||");
            System.out.println("||  6. SALIR                           ||");
            System.out.println("=========================================");
            System.out.println("");
            System.out.print("INGRESE UNA OPCION: ");
            op = ReadInteger(true);
            switch (op) {
                case 1:
                    AgregaFactura(br, cola);
                    break;
                case 2:
                    recibirPago(br, cola, ventas);  
                    break;
                case 3:
                    int fact = 1;
                    Desplegar(br, fact, cola, ventas);
                    break;
                case 4:
                    int vent = 0;
                    Desplegar(br, vent, cola, ventas);
                    break;
                case 5:
                    modificarFactura(br, cola);
                    break;
                case 6:
                    System.out.println("SALIENDO...");
                    break;
                default:
                    System.out.println("INGRESA UNA OPCION VALIDA");
                    //throw new AssertionError();
                    break;
            }
        } while (op != 6);
     
        
    }
    
    //METODO AL QUE SE INGRESA PARA LA OPCION -1-
    public static void AgregaFactura (BufferedReader br, ColaPrior cola) throws IOException{
        
        int numFac = 0;
        double preUni = 0, cantidad = 0, importe = 0;
        String prod = "";
        System.out.println("==============================================");
        System.out.println("PARA SALIR DE LA CAPTURA DE FACTURAS TECLEE: 0");
        System.out.println("EN EL CAMPO - NUMERO DE FACTRUA -");
        System.out.println("==============================================");
        do {
            System.out.println("INGRESE LOS SIGUIENTES DATOS...");
            System.out.print("NUMERO DE FACTURA    : ");
            numFac = ReadInteger(true);          //CONVERTIR LA LECTURA DE STRING A ENTERO
            if (NoNegativo(numFac)) {
                if (!BuscaFactura(cola, numFac)) {
                    if (numFac != 0) { 
                        do{
                            System.out.print("PRECIO UNITARIO      : ");
                            preUni = ReadDouble(true);     //CONVERTIR LA LECTURA DE STRING A DOUBLE
                        }while (!NoCero(preUni)) ;
                        do{
                            System.out.print("CANTIDAD             : ");
                            cantidad = ReadInteger(true);   //CONVERTIR LA LECTURA DE STRING A DOUBLE
                        }while(!NoCero(cantidad));
                        System.out.print("PRODUCTO             : ");
                        prod = ReadString(true);
                        importe = preUni * cantidad;
                        //CREACION DE OBJETO TIPO FACTURA Y SUS PARAMETROS EN EL ORDEN QUE TIENE EL CONSTRUCTOR
                        Factura factura = new Factura(numFac, preUni, cantidad, prod, importe);  
                        //CREACION DE OBJETO TIPO NODO QUE CONTENDRA AL OBJETO FACTURA CREADO EN AL LINEA ANTERIOR
                        Nodo nodo = new Nodo (factura);  
                        //EN LA COLA SE GUARDA LA FACTURA QUE SE INGRESA
                        cola.insert(nodo);    
                    }
                }
            }
        } while (numFac != 0);  
    }
    
    //METODO AL QUE SE INGRESA PARA LA OPCION -2-
    public static void recibirPago(BufferedReader br, ColaPrior cola, Bicola ventas) throws IOException {
        if (cola.empty()) {
            System.out.println("NO HAY FACTURAS POR PAGAR");
            return;
        }

        System.out.print("NUMERO DE FACTURA: ");
        int numFacturaPago;

        try { //INGRESAR UN NUMERO VÁLIDO
            numFacturaPago = Integer.parseInt(br.readLine());
        } catch (NumberFormatException e) {
            System.out.println("NUMERO DE FACTURA INVALIDO");
            return;
        }

        Nodo aux = cola.getFrente();  // Representa la factura que está al frente de la lista de facturas
        Nodo nodoPago = null;         // Representa la factura que queremos pagar

        //RECORREMOS LISTA DE FACTURAS 
        while (aux != null) {
            Factura factura = (Factura) aux.getInfo();
            //Si la factura es encontrada, nodoPago toma el valor de aux
            if (factura.getNumFactura() == numFacturaPago) {
                nodoPago = aux;
                break;
            }
            //Si no se encuentra la factura seguimos buscando
            aux = aux.getAnt();
        }

        //Si se encuentra la factura
        if (nodoPago != null) {
            System.out.print("PAGAR FACTURA #" + numFacturaPago + "? (SI/NO): ");
            String respuesta = br.readLine();

            //Si la respuesta es SI
            if (respuesta.equalsIgnoreCase("si")) {
                //Caso 1: Si la factura está en el frente, se remueve el nodo del frente
                if (nodoPago == cola.getFrente()) {
                    cola.remove();
                } //Caso 2: Si la factura está en medio o al final
                else {
                    //Actualizar enlaces
                    if (nodoPago.getAnt() != null) {
                        nodoPago.getAnt().setSig(nodoPago.getSig());
                    }
                    if (nodoPago.getSig() != null) {
                        nodoPago.getSig().setAnt(nodoPago.getAnt());
                    }
                    //Si la factura eliminada es la última, actualizar el fin
                    if (nodoPago == cola.getFin()) {
                        cola.setFin(nodoPago.getAnt());
                    }
                }

                //Agregamos a la lista de ventas
                ventas.insertFin(new Nodo(nodoPago.getInfo()));
                System.out.println("FACTURA #" + numFacturaPago + " PAGADA");
            } else {
                System.out.println("PAGO CANCELADO");
            }
        } else {
            System.out.println("NO SE ENCONTRO LA FACTURA #" + numFacturaPago);
        }
    }
    
    //METODO AL QUE SE INGRESA PARA LA OPCION -3- y -4-
    public static void Desplegar (BufferedReader br, int opc, ColaPrior cola, Bicola ventas){
        
        switch (opc) {
            case 1:
                System.out.println("==============================================");
                System.out.println("||                 FACTURAS                 ||");
                System.out.println("==============================================");
                if (!cola.empty()) {
                    Nodo aux = cola.getFrente();
                    System.out.printf("%15s %10s %10s %30s %10s %n", "NO. FACTURA", "PRECIO UN.", "CANTIDAD", "PRODUCTO","IMPORTE");
                    while (aux != null) {
                        Factura factura = (Factura) aux.getInfo();
                        factura.ConsultarFactura();
                        aux = aux.getAnt();
                    }
                }else{
                    System.out.println("NO HAY FACTURAS PENDIENTES DE PAGO...");
                }
                break;
            case 0:
                System.out.println("==============================================");
                System.out.println("||                  VENTAS                  ||");
                System.out.println("==============================================");
                if (!ventas.empty()) {
                    Nodo aux = ventas.getFin();
                    System.out.printf("%15s %10s %10s %30s %10s %n", "NO. FACTURA", "PRECIO UN.", "CANTIDAD", "PRODUCTO","IMPORTE");
                    while (aux != null) {
                        Factura factura = (Factura) aux.getInfo();
                        factura.ConsultarFactura();
                        aux = aux.getSig();
                    }
                }else{
                    System.out.println("NO HAY FACTURAS PAGADAS...");
                }
                break;
            default:
                throw new AssertionError("ERROR...");
        }
        
    }
    
    //METODO AL QUE SE INGRESA PARA LA OPCION -5-
    public static void modificarFactura(BufferedReader br, ColaPrior cola) throws IOException {
        int numFactura = -1;

        while (true) {
            try {
                System.out.print("INGRESE NUMERO DE FACTURA A MODIFICAR (0 PARA CANCELAR): ");
                numFactura = Integer.parseInt(br.readLine());

                if (numFactura == 0) {
                    System.out.println("MODIFICACION CANCELADA");
                    return; //salir del método
                }
                break;  //salir del ciclo si fue un número válido
            } catch (NumberFormatException e) {
                System.out.println("ERROR: INGRESA SOLO NUMEROS");
            }
        }

        Nodo actual = cola.getFrente();
        Factura facturaModificar = null;

        //BUSCAMOS LA FACTURA EN LA COLA
        while (actual != null) {
            Factura factura = (Factura) actual.getInfo();
            if (factura.getNumFactura() == numFactura) {
                facturaModificar = factura;
                break;
            }
            actual = actual.getAnt();
        }

        if (facturaModificar != null) {
            System.out.println("> FACTURA: " + facturaModificar.getProducto());
            System.out.println("  PRECIO UNITARIO ACTUAL: " + facturaModificar.getPrecioUnitario());
            System.out.println("  CANTIDAD ACTUAL: " + facturaModificar.getCantidad());
            System.out.println();

            //CAMBIO DE PRECIO
            System.out.println("NUEVO PRECIO UNITARIO (DEJE VACIO PARA NO CAMBIAR):");
            String nuevoPrecioInput = br.readLine();
            if (!nuevoPrecioInput.isEmpty()) {
                try {
                    double nuevoPrecio = Double.parseDouble(nuevoPrecioInput);
                    facturaModificar.setPrecioUnitario(nuevoPrecio);
                } catch (NumberFormatException e) {
                    System.out.println("PRECIO INVALIDO");
                }
            }

            //CAMBIO DE CANTIDAD
            System.out.println("NUEVA CANTIDAD (DEJE VACIO PARA NO CAMBIAR):");
            String nuevaCantidadInput = br.readLine();
            if (!nuevaCantidadInput.isEmpty()) {
                try {
                    double nuevaCantidad = Double.parseDouble(nuevaCantidadInput);
                    facturaModificar.setCantidad(nuevaCantidad);
                } catch (NumberFormatException e) {
                    System.out.println("CANTIDAD INVALIDA");
                }
            }
            //RECALCULAR IMPORTE
            facturaModificar.calcularImporte();
            System.out.println("FACTURA MODIFICADA");
            System.out.println();
        } else {
            System.out.println("NO SE ENCONTRO LA FACTURA #" + numFactura);
        }
    }
    
    //METODOS DE APOYO:
    //METODO PARA BUSCAR UNA FACTURA EN ESPECIFICO
    public static boolean BuscaFactura(ColaPrior cola, int NoFactura){
        boolean fact = false;
        
        Nodo aux = cola.getFrente();
        while (aux != null) {
            Factura buscaFact = (Factura) aux.getInfo();
            if (buscaFact.getNumFactura() == NoFactura) {
                fact = true;
                System.out.println("");
                System.out.println("         <<< ¡¡¡ A D V E R T E N C I A !!! >>>");
                System.out.println("<<<   LA FACTURA QUE INGRESO YA EXISTE EN LOS REGISTROS... >>>");
                System.out.println("<<<       INGRESE UN NUMMERO DE FACTURA DIFERENTE... >>>");
                System.out.println("");
                break;
            }
            aux = aux.getAnt();
        }
        return fact;
    }
    
    public static boolean NoNegativo (int entero){
        boolean noneg = false;
        
        if (entero >= 0) {
            noneg = true;
        }else{
            System.out.println("<<<   NO SE ACEPTAN NUMEROS NEGATIVOS   >>>");
        }
        return noneg;
    }
    
    public static boolean NoCero(double noCero){
        
        boolean nocer = false;
        
        if (noCero > 0) {
            nocer = true;
        }else{
            System.out.println("<<<   NO SE ACEPTAN NUMEROS IGUAL O MENORES A CERO   >>>");
        }
        return nocer;
    }
}