import java.util.Scanner;
public class Ejercicio6
{
   public static void main(String []args) {
       //Variables
       Scanner sc = new Scanner(System.in);
       int inumero = 0;
       //int icontador= 1;
       
       //Proceso
       System.out.print("Introduce un número: ");
       inumero = sc.nextInt();
       
       for(int icontador = 1; inumero >= icontador; icontador++) {
           System.out.println(icontador);           
       }
       
       /*do {
           System.out.println(icontador);
           icontador ++;           
       } while (inumero >= icontador);*/
   }
}