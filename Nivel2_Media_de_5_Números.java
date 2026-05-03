package Lista8_Para_For;
import java.util.Scanner;

public class Nivel2_Media_de_5_Números {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Digite 5 números: ");
        int soma = 0;

        for (int i = 0; i < 5; i++) {
            soma += sc.nextInt();
        }
        System.out.println("Media: " + (soma / 5.0));
        sc.close();
    }
}
