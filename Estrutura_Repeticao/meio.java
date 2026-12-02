import java.util.Scanner;
public class meio {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
            int intervalo_10_50 = 0;
            int fora = 0;

        for (int i = 1; i <=20 ; i++) {

            System.out.print("Digite o numero = ");
            int n = sc.nextInt();

            if (n >=10 && n <=50){
                intervalo_10_50++;
            } else {
                fora++;
            }

        }

        System.out.println("Quantidades de numeros dentro do intervalo é " + intervalo_10_50);
        System.out.println("Quantidades de numeros fora é " + fora);
    }
}
