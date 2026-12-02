import java.util.Scanner;
public class Repeticao {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int positivos = 0;

        int nota;

        for (int i = 1; i <= 10 ; i++) {

            System.out.print("Digite nota " + (i) + " = ");
            nota = sc.nextInt();

            if (nota > 0) {

                positivos++;
            }



        }

        System.out.println("A quantidade de notas positivas é = " + positivos);




    }
}
