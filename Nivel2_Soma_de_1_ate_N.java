package Lista8_Para_For;
import java.util.Scanner;

public class Nivel2_Soma_de_1_ate_N {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Digite N: ");
        int n = sc.nextInt(), soma = 0;

        for (int i = 1; i <= n; i++) {
            System.out.println(soma);
        }
        sc.close();
    }
}
