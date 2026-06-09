package pkg1erparcial;

import java.util.Scanner;


/**
 *
 * @author Edwis Jimenez
 */
public class Main {//Clase MAIN
    public static void main(String[] args) {
        double n1 = 0;
        double n2 = 0;
        
        CalculadoraMatematica calculo = new CalculadoraMatematica(n1, n2);//Objeto calculo de clase CalculadoraMatematica

        int opcion;
        boolean salida = false;
        Scanner scanner = new Scanner(System.in);
          
        do{
            //Menu
            System.out.println("===== CALCULADORA MATEMATICA =====");
            System.out.println("1. Ingresar numeros");
            System.out.println("2. Sumar");
            System.out.println("3. Restar");
            System.out.println("4. Multiplicar");
            System.out.println("5. Dividir");
            System.out.println("0. Salir");
            System.out.println("==================================");
            System.out.print("Seleccione una opcio6n: ");
            opcion = scanner.nextInt();//leer opcion
            
            switch(opcion){//Switch case
                case 1:
                    //Pedirle al usuario el primer numero
                    System.out.print("Ingrese el primer numero: ");
                    n1 = scanner.nextDouble();//Leer lo que el usuario ingresa
                    
                    //Pedirle al usuario el segundo numero
                    System.out.print("Ingrese el segundo numero: ");
                    n2 = scanner.nextDouble();    
                    break;
                case 2:
                    System.out.println(n1 + " + " + n2 + " = " + (calculo.sumar(n1, n2)));//Sumar y mostrar
                    break;
                case 3:
                    System.out.println(n1 + " - " + n2 + " = " + (calculo.restar(n1, n2)));//Restar y  mostrar
                    break;
                case 4:
                    System.out.println(n1 + " x " + n2 + " = " + (calculo.multiplicar(n1, n2)));//Multiplicar y mostrar
                    break;
                case 5:
                    System.out.println(n1 + " / " + n2 + " = " + (calculo.dividir(n1, n2)));//Dividir y mostrar
                    break;
                case 0:
                    salida = true;//Establecer salida como true
                    break;
                default:
                    System.out.println("Opcion invalida!");//default opcion invalida
                    break;
            }
        }while(salida != true);//Mientras opcion sea diferente a true se muestra el menu
        scanner.close();//cerrar el scanner
    }
}
