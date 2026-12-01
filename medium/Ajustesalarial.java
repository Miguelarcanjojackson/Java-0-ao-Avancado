import java.util.Scanner;
public class Ajustesalarial {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite o tempo de serviço = ");
        int servico = sc.nextInt();
        System.out.println("");

        System.out.print("Digite seu salario = ");
        double salario = sc.nextDouble();
        System.out.println("");

        if (salario < 2000){

            if (servico >=10){

                double salario_final = (salario * 0.17 ) + salario;
                System.out.print("Salario final foi de = " + salario_final + " Com ajuste de 17%");

            } else {

                double salario_final = (salario * 0.15) + salario;
                System.out.print("Salario final foi de = " + salario_final + " Com ajuste de 15%");

            }

        } else if (salario >=2000 && salario <= 5000) {

            if (servico >= 10) {

                double salario_final = (salario * 0.12) + salario;
                System.out.print("Salario final foi de = " + salario_final + " Com ajuste de 12%");

            } else {
                double salario_final = (salario * 0.10) + salario;
                System.out.print("Salario final foi de = " + salario_final + " Com ajuste de 10%");
            }


        }

            else if (salario > 5000) {

                if (servico >=10){
                    double salario_final = (salario * 0.07);
                    System.out.print("Salario final foi de = " + salario_final + " Com ajuste de 7%");

                } else {
                    double salario_final = (salario * 0.05);
                    System.out.print("Salario final foi de = " + salario_final + " Com ajuste de 5%");
                }



            }
    }
}
