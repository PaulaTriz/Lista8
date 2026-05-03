package Lista8_Para_For;
import java.util.Scanner;

public class Nivel3_Menor_de_5 {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Digite 5 números: ");
        int menor = sc.nextInt();

        for (int i = 1; i < 5; i++) {
            int n = sc.nextInt();
            if (n < menor) menor = n;
        }
        System.out.println("Menor: " + menor);
        sc.close();
    }
}
