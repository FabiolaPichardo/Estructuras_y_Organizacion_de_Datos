package Pilas;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Stack;

public class pbaPila {

    //EJERCICIO 1
    public boolean validaFormato(String cad) {
        if (cad.length() % 2 == 0) {
            return false; // La longitud debe ser impar
        }
        int mitad = cad.length() / 2;

        Pila obj1 = new Pila(cad.length());
        Pila obj2 = new Pila(cad.length());
        Pila obj3 = new Pila(cad.length());

        int i = 0;
        // Se llena la pila 1 y 2 con los valores de la cadena
        while (i < cad.length()) {
            obj1.push(cad.charAt(i));
            obj2.push(cad.charAt(i));
            i++;
        }
        // Se llena la pila 3 con los datos de la pila 2, pero invertidos
        while (!obj2.empty()) {
            obj3.push(obj2.pop());
            //System.out.println("Cadena invertida: "+cad.charAt(i));
        }

        // Comparar la pila 1 y 3
        boolean ban = false, ban2 = true;
        while (!obj1.empty() && ban2) {
            if (cad.charAt(mitad) == 'C') {
                ban = true; // Validar si hay una 'C' en la pila
            }     //if(obj1.stacktop().equals("C")) ban = true; 
            if (obj1.pop() == obj3.pop()) {  // Las pilas deben ser iguales
                ban2 = true;
            } else {
                ban2 = false;
            }
        }
        return ban && ban2;  //Si se cumplen es valida
    }

    //EJERCICIO 2
    public static void convertirAPosfija(String infija) {
        Pila operadores = new Pila(infija.length());
        Pila variables = new Pila(infija.length());

        // Recorrer toda la expresión infija:
        for (int i = 0; i < infija.length(); i++) {
            char caracter = infija.charAt(i);

            if (Character.isLetter(caracter)) { //1. Si el dato es una letra, se guarda en la pila de variables.
                variables.push(caracter);
            } else if (caracter == '(') {       //2. Si el dato es parentesis izquierdo, se apila en los operadores
                operadores.push(caracter);
            } else if (caracter == ')') {       //2.1. Si el dato es parentesis derecho, se desapilan los operadores hasta llegar a un '('
                while (!operadores.empty() && (char) operadores.stacktop() != '(') {
                    variables.push(operadores.pop());
                }
                operadores.pop();               //2.2. Ahora se elimina el '('
            } 
            else { //3. Si no, es otro de los operadores
                while (!operadores.empty() && prioridad(caracter) <= prioridad((char) operadores.stacktop())) {
                    variables.push(operadores.pop()); //3.1. Si su prioridad es menor al tope se vacía la pila
                }
                operadores.push(caracter); //3.2. Se inserta el operador
            }
        }
        // Al terminar de recorrer la expresion hay que vaciar la pila de operadores a la de variables...
        while (!operadores.empty()) {
            variables.push(operadores.pop());
        }
        System.out.print("- Su version posfija es: "); //...y se muestra el resultado en su forma posfija
        for (Object obj : variables.getP()) {
            if (obj != null) {
                System.out.print(obj);
            }
        } System.out.println();
    }

    public static int prioridad(char ope) {
        switch (ope) {
            case '$': return 3;
            case '/': case '*': return 2;
            case '+': case '-': return 1;
            default: return -1;
        }
    }

    //EJERCICIO 3
    public static int evaluar(char operador, int b, int a) {
        switch (operador) {
            case '+': return a + b;
            case '-': return a - b;
            case '*': return a * b;
            case '/':
                if (b == 0) throw new ArithmeticException("No puedo dividir entre cero :(");
                return a / b;
            case '$': return (int) Math.pow(a, b);
            default: throw new IllegalArgumentException("Operador desconocido: " + operador);
        }
    }

    public static void evaluarOperacion(String operacion) {
    Pila numeros = new Pila(operacion.length());
    Pila operadores = new Pila(operacion.length());

    for (int i = 0; i < operacion.length(); i++) {
        char caracter = operacion.charAt(i);

        if (Character.isDigit(caracter)) {
            numeros.push(caracter - '0');  //Si es numero, pasarlo de char a int (en ASCII '0' es 48)
            /* StringBuilder numero = new StringBuilder();
            while (i < operacion.length() && Character.isDigit(operacion.charAt(i))) {
                numero.append(operacion.charAt(i));
                i++;
            }
            i--; // Ajustar el índice porque el for lo incrementará
            numeros.push(Integer.parseInt(numero.toString()));*/
        } else if (caracter == '(') {       //2. Si es parentesis izquierdo, se apila en los operadores
            operadores.push(caracter);
        } else if (caracter == ')') {       //2.1. Si es parentesis derecho, se desapilan los operadores hasta llegar a un '('
            while (!operadores.empty() && (char)operadores.stacktop() != '(') {
                int b = (int)numeros.pop();
                int a = (int)numeros.pop();
                char operador = (char)operadores.pop();
                numeros.push(evaluar(operador, b, a));
            }
            operadores.pop();               //2.3. Ahora se elimina el '('
        }
        else {
            while (!operadores.empty() && prioridad(caracter) <= prioridad((char)operadores.stacktop())) {
                int b = (int)numeros.pop();
                int a = (int)numeros.pop();
                char operador = (char)operadores.pop();
                numeros.push(evaluar(operador, b, a));
            }
            operadores.push(caracter);
        }
    }
    while (!operadores.empty()) {
        int b = (int)numeros.pop();
        int a = (int)numeros.pop();
        char operador = (char)operadores.pop();
        numeros.push(evaluar(operador, b, a));
    }
    System.out.println("- El resultado es: " +numeros.pop());
    System.out.println();
}



    //MAIN
    public static void main(String[] args) throws IOException {
        pbaPila pbaObj = new pbaPila();
        String cadena;
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        pbaPila objetoPila = new pbaPila();
        int op = 0;

        do {
            System.out.println("================ MENU PILAS ================");
            System.out.println("1. Validar formato de una cadena");
            System.out.println("2. Convertir una expresion infija a posfija");
            System.out.println("3. Evaluar una operacion");
            System.out.println("9. Salir");
            System.out.println("--------------------------------------------");
            System.out.print(">> Ingresa una opcion: ");
            op = Integer.parseInt(br.readLine());
            System.out.println("");

            switch (op) {
                case 1:
                    System.out.print("Ingresa una cadena: ");
                    cadena = br.readLine();
                     // Leer la cadena
                    if (objetoPila.validaFormato(cadena)) {
                        System.out.println("Formato valido, patron: xyCyx");
                    } else {
                        System.out.println("Formato NO valido, patron: xyCyx");
                    }
                    System.out.println();
                    break;

                case 2:
                    System.out.print("Ingresa una expresion infija: ");
                    cadena = br.readLine();
                    pbaObj.convertirAPosfija(cadena);
                    System.out.println();
                    break;
                
                case 3:
                    System.out.print("Ingresa una operacion: ");
                    cadena = br.readLine();
                    pbaObj.evaluarOperacion(cadena);
                    break;

                case 9:
                    System.out.println("Saliendo...");
                    System.out.println("");
                    break;

                default:
                    System.out.println("Opcion no valida");
                    System.out.println();
                    break;
            }
        } while (op != 9);
    }
}