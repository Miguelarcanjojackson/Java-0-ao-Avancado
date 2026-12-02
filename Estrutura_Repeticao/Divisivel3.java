import java.util.Scanner;
public class Divisivel3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int divisiveis_3 = 0;

        for (int i = 1; i <=10 ; i++) {

            System.out.print("Digite 15 numeros = ");
            int n = sc.nextInt();

            if (n % 3 ==0){

                divisiveis_3++;
            }

        }


        System.out.println("Dos 15 numeros a quantidades de numeros divisiveis por 3 é = " + divisiveis_3);
    }
}
