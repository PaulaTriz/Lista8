package Lista8_Para_For;
import java.util.Scanner;

public class Nivel4_Fibonacci {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Fibonacci: ");
        int a = 0, b = 1;

        for (int i = 0; i < 10; i++) {
            System.out.println(a);
            int temp = a + b;
            a = b;
            b = temp;
        }
        sc.close();
    }
}
