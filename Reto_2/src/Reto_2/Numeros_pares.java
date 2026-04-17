package Reto_2;
import java.util.Scanner;

public class Numeros_pares {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Ingrese el número límite: ");
        int limite = scanner.nextInt();
        int contador = 0;
        int sumaPares = 0;
        
        while (contador <= limite) {
            if (contador % 2 == 0) {
                sumaPares = sumaPares + contador;
            }
            contador++;
        }
        
        System.out.println("La suma de los números pares desde 0 hasta " + limite + " es: " + sumaPares);
        scanner.close(); 
    }
}
