package Lista8_Para_For;
import java.util.Scanner;

public class Nivel1_Contar_de_0_a_100_de_5_em_5 {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Contando um número de 5 em 5: ");
        for (int i = 0; i <= 100; i += 5) {
            System.out.println(i);
        }
        sc.close();
    }
}
