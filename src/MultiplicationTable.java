import java.util.Scanner;

public class MultiplicationTable {

    static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite um numero: ");
        int numero = scanner.nextInt();

        int contador = 1;

        System.out.println("Tabuada do Numero " + numero + ":");

        while (contador <= 10) {
            System.out.println(numero + " x " + contador + " = " + (numero * contador));
            contador++;
        }

        scanner.close();
    }
}
