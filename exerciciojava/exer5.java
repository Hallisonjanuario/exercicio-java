import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

public class exer5 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Random random = new Random();

        int sorteado = random.nextInt(100) + 1;

        ArrayList<Integer> tentativas = new ArrayList<>();

        int palpite;

        do {
            System.out.print("Digite seu palpite: ");
            palpite = sc.nextInt();

            tentativas.add(palpite);

            if (palpite < sorteado) {
                System.out.println("Muito baixo!");
            } 
            else if (palpite > sorteado) {
                System.out.println("Muito alto!");
            }

        } while (palpite != sorteado);

        System.out.println("Você acertou!");

        System.out.println("Tentativas: " + tentativas.size());

        for (int t : tentativas) {
            System.out.print(t + " ");
        }

        sc.close();
    }
}