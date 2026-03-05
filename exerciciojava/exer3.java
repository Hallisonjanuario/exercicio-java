import java.util.Random;

public class exer3 {

    public static void main(String[] args) {

        Random random = new Random();

        int[] numeros = new int[10];

        int maior = 0;
        int menor = 101;

        for (int i = 0; i < 10; i++) {
            numeros[i] = random.nextInt(100) + 1;

            if (numeros[i] > maior) {
                maior = numeros[i];
            }

            if (numeros[i] < menor) {
                menor = numeros[i];
            }
        }

        for (int n : numeros) {
            System.out.print(n + " ");
        }

        System.out.println();
        System.out.println("Maior: " + maior);
        System.out.println("Menor: " + menor);
    }
}