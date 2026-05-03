package Lista8_Para_For;
import java.util.Scanner;

public class Nivel1_Números_pares_de_0_a_20 {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Pares de 0 a 20: ");
        for (int i = 0; i <= 20; i++) {
            if (i % 2 == 0);
            System.out.println(i);
        }
        sc.close();
    }
}
