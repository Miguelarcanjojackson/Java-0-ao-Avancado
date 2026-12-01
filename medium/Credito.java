import java.util.Scanner;
public class Credito {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("----- Clasificação de Credito ------");
        System.out.print("Digite o valor da renda mensal = ");
        double renda_mensal = sc.nextDouble();
        System.out.println("");

        sc.nextLine();

        System.out.print("Possui dividas? = ");
        String s_n = sc.nextLine();



        if (s_n.equalsIgnoreCase("s")){

            System.out.print("Digite o valor da divida = ");
            double valor_dividas = sc.nextDouble();
            System.out.println("");

            if (renda_mensal > 5000 && valor_dividas <= 2000){
                System.out.println("Risco moderado");
            } else {
                System.out.println("Risco alto");
            }

        }
        else {
            System.out.println("Sua renda mensal é = " + renda_mensal + " e 0 dividas , risco baixo");
        }



    }
}
