import java.util.Random;
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner MIO = new Scanner(System.in);
        Random  aleatorio = new Random();
        int d1;
        int d2;
        int suma_d1=0;
        int suma_d2=0;
        int total1=0;
        int total2=0;
        do {
            d1 = aleatorio.nextInt(6) + 1;
            System.out.println("El dado 1 es :" +d1);
            d2 = aleatorio.nextInt(6) + 1;
            System.out.println("El dado 2 es: " +d2);
            suma_d1=suma_d1+d1;
            suma_d2=suma_d2+d2;
        }while(d1!=d2);{
        System.out.println("El valor del dado 1 es :" +suma_d1);
        System.out.println("El valor del dado 2 es :" +suma_d2);
        if(suma_d1>suma_d2){
            System.out.println("El dado 1 gana");
        }else if(suma_d1<suma_d2){
            System.out.println("El dado 2 gana");
        }
    }







        }
    }
