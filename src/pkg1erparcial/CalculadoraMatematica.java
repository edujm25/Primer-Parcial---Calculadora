package pkg1erparcial;

/**
 *
 * @author Edwis Jimenez
 */
public class CalculadoraMatematica {//Clase CalculadoraMatematica
    private double numero1;
    private double numero2;
    
    //Constructor CalculadoraMatematica
    public CalculadoraMatematica(double numero1, double numero2){
        this.numero1 = numero1;
        this.numero2 = numero2;
    }
    
    //Setter para dar valor a numero1
    public void setNumero1(double numero1){
        this.numero1 = numero1;
    }
    
    //Setter para dar valor a numero2
    public void setNumero2(double numero1){
        this.numero1 = numero1;
    }
    
    //Se suman a + b y se retorna
    public double sumar(double numero1, double numero2){
        return (numero1 + numero2);
    }
    
    //Se restan a - b y se retorna
    public double restar(double numero1, double numero2){
        return (numero1 - numero2);
    }
    
    //Se multiplican a * b y se retorna
    public double multiplicar(double numero1, double numero2){
        return (numero1 * numero2);
    }
    
    //Se dividen a / b y se retorna
    public double dividir(double numero1, double numero2){
        if (numero2 == 0) { //Si numero 2 es igual a 0 se imprime un mensaje de error y retorna 0
            System.out.println("No se puede dividir entre cero");
            return 0;
        }
        else{// de lo contrario retorna la division de los numeros
            return (numero1 / numero2);
        }
    }
}