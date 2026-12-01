import java.util.Scanner;
public class Pedagio {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite o seu tempo de serviço = ");
        int tempo_servico = sc.nextInt();
        System.out.println("");

        System.out.print("Digite o seu salario = ");
        double salario = sc.nextDouble();
        System.out.println("");

        if (tempo_servico >= 5 && tempo_servico < 10) {

            if (salario <= 3000){

                double valor_final = (salario + 1000) + 500;

                System.out.println("Bonus 1000R$ reais + auxilio 500R$ reais, valor total_final = " + valor_final);
            }

            else {
                double valor_final = salario + 1000;
                System.out.println("Bonus de 1000 reais valor final = " + valor_final);
            }

        } else if (tempo_servico >= 10) {

            double valor_final = salario + 1500;
            System.out.println("Bonus de 1500 reais valor final = " + valor_final);



        }
    }
}
