import java.util.Scanner;
public class Evento {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite sua idade = ");
        int idade = sc.nextInt();
        System.out.println("");

        sc.nextLine();

        System.out.print("Possui responsavel? = ");
        String responsavel = sc.nextLine();
        System.out.println("");



        System.out.print("Possui ingresso? = ");
        String ingresso = sc.nextLine();
        System.out.println("");

        if (idade >=18 && ingresso.equalsIgnoreCase("s")){

            System.out.print("Entrada permitida!!!");

        } else if (((idade < 18 && responsavel.equalsIgnoreCase("s")) && (ingresso.equalsIgnoreCase("s")) )) {

            System.out.print("Entrada permitida!!!");
        } else {
            System.out.println("Entrada negada!!");
        }


    }
}
