package Lista8_Para_For;
import java.util.Scanner;

public class Nivel3_Maior_de_5 {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Digite 5 números: ");
        int maior = sc.nextInt();

        for (int i = 1; i < 5; i++) {
            int n = sc.nextInt();
            if (n > maior) maior = n;
        }
        System.out.println("Maior: " + maior);
        sc.close();
    }
}
