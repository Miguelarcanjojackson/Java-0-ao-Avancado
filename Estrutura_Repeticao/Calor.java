import java.util.Scanner;
public class Calor {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int dias_frios = 0;
        int dias_agradavel = 0;
        int dias_quente = 0;


        for (int i = 1; i <=10 ; i++) {

            System.out.print("Digite a temperatura do dia " + i + " = ");
            int temperatura = sc.nextInt();

            if (temperatura < 15){

                dias_frios++;

            } else if (temperatura >=15 && temperatura <=25) {

                dias_agradavel++;

            } else if (temperatura > 25) {
                dias_quente++;

            }

        }

        System.out.println("Quantidade de dias quentes é = " + dias_quente);
        System.out.println("Quantidade de dias frios é = " + dias_frios);
        System.out.println("Quantidade de dias agradavel é = " + dias_agradavel);
    }
}
