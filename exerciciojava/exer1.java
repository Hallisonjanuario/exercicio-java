import java.util.Random;
import java.util.Scanner;

public class exer1 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Random random = new Random();

        int sorteado = random.nextInt(10) + 1;

        System.out.print("Digite um número (1 a 10): ");
        int palpite = sc.nextInt();

        if (palpite == sorteado) {
            System.out.println("Você acertou!");
        } else {
            System.out.println("Você errou!");
        }

        System.out.println("Número sorteado: " + sorteado);

        sc.close();
    }
}