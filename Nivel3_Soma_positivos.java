package Lista8_Para_For;
import java.util.Scanner;

public class Nivel3_Soma_positivos {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Digite 6 números: ");
        int soma = 0;

        for (int i = 0; i < 6; i++) {
            int n = sc.nextInt();
            if (n > 0) soma += n;
        }
        System.out.println("Soma: " + soma);
        sc.close();
    }
}
