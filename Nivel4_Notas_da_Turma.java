package Lista8_Para_For;
import java.util.Scanner;

public class Nivel4_Notas_da_Turma {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Digite 10 notas: ");
        int aprovados = 0, reprovados = 0;

        for (int i = 0; i < 10; i++) {
            double nota = sc.nextDouble();
            if (nota >= 7) aprovados++;
            else reprovados++;
        }
        System.out.println("Aprovados: " + aprovados);
        System.out.println("Reprovados: " + reprovados);
        sc.close();
    }
}
