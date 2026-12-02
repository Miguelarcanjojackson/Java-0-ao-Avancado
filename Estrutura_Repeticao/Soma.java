import java.util.Scanner;
public class Soma {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int positivos = 0;
        int negativos = 0;


        for (int i = 1; i <=10 ; i++) {

            System.out.print("Digite numero " + i + " = ");
            int n1 = sc.nextInt();

            if (n1 > 0){
                positivos = positivos + n1;
            } else {
                negativos = negativos + n1;
            }

        }

        System.out.println("A soma entre os numeros negativos são = " + positivos);
        System.out.println("A soma entre os numeros positivos são = " + negativos);

    }
}
