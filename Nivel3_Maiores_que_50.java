package Lista8_Para_For;
import java.util.Scanner;
public class Nivel3_Maiores_que_50 {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Digite 8 números: ");
        int cont = 0;

        for (int i = 0; i < 8; i++) {
            if (sc.nextInt() > 50) cont++;
        }
        System.out.println("Quatidade: " + cont);
        sc.close();
    }
}
