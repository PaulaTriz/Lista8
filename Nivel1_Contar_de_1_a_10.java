package Lista8_Para_For;
import java.util.Scanner;

public class Nivel1_Contar_de_1_a_10 {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Digite um número para iniciar a contagem: ");

        for (int i = 1; i <= 10; i++) {
            System.out.println(i);
        }
        sc.close();
    }
}
