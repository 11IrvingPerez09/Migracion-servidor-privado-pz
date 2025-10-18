import java.util.Scanner;

public class promedio {
    /**
     * @param args
     */
    public static void main(String[] args) {
         //crear el objeto tipo escaner
    
     Scanner calificacion= new Scanner( System.in);
     //DECLARAR VARIABLES
      float cal1, cal2, cal3, cal4, promedio;
      // solicitar al usuario ingresas las calificaciones 
      System.out.println("Ingresa las calificaciones obtenidas");
      cal1= calificacion.nextFloat();
      cal2= calificacion.nextFloat();
      cal3= calificacion.nextFloat();
      cal4= calificacion.nextFloat();

      //CALCULAMOS EL PROMEDIO

        promedio= (cal1 + cal2 + cal3 + cal4)/4;

     //MOSTRAMOS EL PROMEDIO OBTENIDO 

     System.out.println("El promedio obtenido es:" + promedio); 

    



     }
}