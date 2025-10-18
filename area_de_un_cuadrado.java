// importamos la libreria scanner para solicitar al usuario ingresar los datos
import java.util.Scanner;

public class area_de_un_cuadrado {
    public static void main(String[] args) {
        //Ingresamos la libreria Scanner para que el usuario pueda ingrersar los datos

    Scanner sc = new Scanner(System.in);


  //Solicitamos al usuario ingresar los datos 

    System.out.println("Ingresa el valor de uno de los lados del cuadrado");
    // para que al usuario le aparezca en la terminal la opcion de ingresar el valor de un lado usamos

    int lado = sc.nextInt();

    //Le pedimos al sistemas realizar la operacion y mostrarla en pantalla
 int area = (lado*lado);

    System.out.println("El area del cuadrado es:" + area );
    }
}

