import java.util.Scanner;
public class Impares {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int pares = 0;
        int impares = 0;

        for (int i = 1; i <=10 ; i++) {

            System.out.print("Digite numero " + i + " = ");
            int n = sc.nextInt();

            if (n % 2 == 0){
                pares++;
            }else {
                impares++;
            }

        }

        System.out.println("A quantidade de numeros pares é = " + pares + " E numeros impares é = " + impares);
    }
}
