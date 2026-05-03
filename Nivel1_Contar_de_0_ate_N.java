package Lista8_Para_For;
import java.util.Scanner;

public class Nivel1_Contar_de_0_ate_N {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Digite N: ");
        int n = sc.nextInt();

        for (int i = 0; i <= n; i++) {
            System.out.println(i);
        }
        sc.close();
    }
}
