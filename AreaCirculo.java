import java.util.Scanner;
public class AreaCirculo {

    public static void main(String[] args) {
        
        Scanner sc= new Scanner( System.in);

        System.out.println("Ingresa el RADIO de tu circulo: ");
        double radio= sc.nextDouble();

        double diametro= 2* radio;
        double perimetro= Math.PI * diametro;
        double area= (Math.PI * radio * radio);
        double circunferencia= 2 * Math.PI * radio;

        System.out.println("El area de tu circulo es: " + area);

        System.out.println("El perimetro de tu circulo es: " + perimetro);

        System.out.println("La circunferencia del circulo es: " + circunferencia);

    }
}
