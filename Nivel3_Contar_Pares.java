package Lista8_Para_For;
import java.util.Scanner;

public class Nivel3_Contar_Pares {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Digite 10 números: ");
        int cont = 0;

        for (int i = 0; i < 10; i++) {
            if (sc.nextInt() % 2 == 0) cont++;
        }
        System.out.println("Pares: " + cont);
        sc.close();
    }
}
