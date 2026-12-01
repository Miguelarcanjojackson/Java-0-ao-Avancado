import java.util.Scanner;
public class Media_escolar {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite sua nota 1 = ");
        double n1 = sc.nextDouble();
        System.out.println("");

        System.out.print("Digite sua nota 2 = ");
        double n2 = sc.nextDouble();
        System.out.println("");


        double media_final = (n1 + n2) / 2;

        if (media_final >=7){

            System.out.println("Aprovado sua media foi " + media_final);

        } else if (media_final >= 4 && media_final <= 6.9) {

            System.out.println("Exame final sua media foi " + media_final);

            System.out.print("Digite sua nota 1 exame = ");
            double n1_exame = sc.nextDouble();
            System.out.println("");

            System.out.print("Digite sua nota 2 exame = ");
            double n2_exame = sc.nextDouble();

            double media_final_exame = n1 + n2;

            System.out.println("Sua media final foi " + media_final);


        } else if (media_final <4) {

            System.out.println("Reprovado sua media foi = " + media_final);

        }
    }
}
