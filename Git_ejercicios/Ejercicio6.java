import java.util.Scanner;
public class Ejercicio6
{
   public static void main(String []args) {
       //Variables
       Scanner sc = new Scanner(System.in);
       int inumero = 0;
       int icontador= 1;
       
       //Proceso
       System.out.print("Introduce un número: ");
       inumero = sc.nextInt();
       
       do {
           System.out.println(icontador);
           icontador ++;           
       } while (inumero >= icontador);
   }
}