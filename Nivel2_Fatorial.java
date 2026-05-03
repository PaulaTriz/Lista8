package Lista8_Para_For;
import java.util.Scanner;

public class Nivel2_Fatorial {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Digite um número: ");
        int n = sc.nextInt(), fat = 1;

        for (int i = 1; i <= n; i++) fat *= i;
        System.out.println(fat);
        sc.close();
    }
}

