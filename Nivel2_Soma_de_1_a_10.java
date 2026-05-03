package Lista8_Para_For;
import java.util.Scanner;

public class Nivel2_Soma_de_1_a_10 {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Digite um número de 1 a 10: ");
        int soma = sc.nextInt();

        for (int i = 1; i <= 10; i++) {
            soma += i;

            System.out.println(soma);
            sc.close();
        }
    }
}