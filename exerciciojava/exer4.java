import java.util.ArrayList;
import java.util.Scanner;

public class exer4 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArrayList<Integer> lista = new ArrayList<>();

        int num;

        do {
            System.out.print("Digite um número: ");
            num = sc.nextInt();

            if (num != 0) {
                lista.add(num);
            }

        } while (num != 0);

        int soma = 0;

        for (int n : lista) {
            soma += n;
        }

        int quantidade = lista.size();

        double media = 0;

        if (quantidade > 0) {
            media = (double) soma / quantidade;
        }

        System.out.println("Quantidade: " + quantidade);
        System.out.println("Soma: " + soma);
        System.out.println("Média: " + media);

        sc.close();
    }
}