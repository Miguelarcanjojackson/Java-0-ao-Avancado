import java.util.Scanner;
public class Pedagio_v2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("----Bem vindo ao estacionamento -----");
        System.out.print("Digite a quantidade de horas que deseja ficar = ");
        int horas = sc.nextInt();
        System.out.println("");

        System.out.print("Voçe é vip = ");
        String vip = sc.nextLine();
        System.out.println("");

        if (vip.equalsIgnoreCase("s")){

            if (horas <=5){

                double valor_final = (horas * 5) + 5;
                double desconto = 0.20;
                double total_pagar = (valor_final * desconto) - valor_final;

                System.out.println("Valor final total á pagar é = " + total_pagar + " R$");

            } else if (horas > 5) {

                double desconto = 0.20;
                double valor_final_pagar = (30 * 0.20) - 30;

                System.out.println("Valor final total á pagar é = " + valor_final_pagar + " R$");
            }
        } else {

            if (horas <=5){

                double valor_final = (horas * 5) + 5;
                System.out.println("Valor final total á pagar é = " + valor_final + " R$");

            } else if (horas > 5) {

                System.out.println("Valor final á pagar é = 30R$");
            }


        }
    }
}
