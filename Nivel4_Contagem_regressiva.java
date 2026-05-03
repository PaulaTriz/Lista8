package Lista8_Para_For;
import java.util.Scanner;

public class Nivel4_Contagem_regressiva {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Digite um número para iniciar a contagem: ");
        for (int i = 10; i >= 0; i--) {
            System.out.println(i);
        }
        System.out.println("Lançamento autorizado!: ");
        sc.close();
    }
}
