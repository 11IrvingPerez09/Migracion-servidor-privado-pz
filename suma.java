import java.util.Scanner;
public class suma{
public static void main (String[] arg){

  Scanner numeros= new Scanner (System.in);
float num1, num2, resultado;

System.out.println("Ingresa el primer numero");
 
num1= numeros.nextFloat();
num2= numeros.nextFloat();

resultado= (num1+num2);

System.out.println("El resultado de la suma es: " + resultado);

   }
}