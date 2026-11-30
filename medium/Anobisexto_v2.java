import java.util.Scanner;
public class Anobisexto_v2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite o ano = ");
        int ano = sc.nextInt();
        System.out.println("");




        if ((ano % 4 == 0 && ano % 100 != 0) || (ano % 400 == 0)){

            System.out.print("Ano bisexto");
            System.out.println("");
            sc.nextLine();

            System.out.print("Digite o mes = ");
            String mes = sc.nextLine();
            System.out.println("");

            System.out.print("Digite o dia = ");
            int dia = sc.nextInt();

            if (((mes.equalsIgnoreCase("fervereiro")) && dia <= 29)) {

                System.out.println("Dados Correto");
                System.out.println("O ano " + ano + " é bisexto e o mes é " + mes + " Dias = " + dia );

            } else if (((mes.equalsIgnoreCase("janeiro")) && dia <= 31)) {

                System.out.println("Dados Correto");
                System.out.println("O ano " + ano + " é bisexto e o mes é " + mes + " Dias = " + dia );

            } else if (((mes.equalsIgnoreCase("março")) && dia <= 31)) {

                System.out.println("Dados Correto");
                System.out.println("O ano " + ano + " é bisexto e o mes é " + mes + " Dias = " + dia );

            }  else if (((mes.equalsIgnoreCase("maio")) && dia <= 31)) {

                System.out.println("Dados Correto");
                System.out.println("O ano " + ano + " é bisexto e o mes é " + mes + " Dias = " + dia );

            }  else if (((mes.equalsIgnoreCase("julho")) && dia <= 31)) {

                System.out.println("Dados Correto");
                System.out.println("O ano " + ano + " é bisexto e o mes é " + mes + " Dias = " + dia );

            }  else if (((mes.equalsIgnoreCase("Agosto")) && dia <= 31)) {

                System.out.println("Dados Correto");
                System.out.println("O ano " + ano + " é bisexto e o mes é " + mes + " Dias = " + dia );

            }  else if (((mes.equalsIgnoreCase("Outubro")) && dia <= 31)) {

                System.out.println("Dados Correto");
                System.out.println("O ano " + ano + " é bisexto e o mes é " + mes + " Dias = " + dia );

            }  else if (((mes.equalsIgnoreCase("Dezembro")) && dia <= 31)) {

                System.out.println("Dados Correto");
                System.out.println("O ano " + ano + " é bisexto e o mes é " + mes + " Dias = " + dia );

            }  else if (((mes.equalsIgnoreCase("abril")) && dia <= 30)) {

                System.out.println("Dados Correto");
                System.out.println("O ano " + ano + " é bisexto e o mes é " + mes + " Dias = " + dia );

            }  else if (((mes.equalsIgnoreCase("junho")) && dia <= 30)) {

                System.out.println("Dados Correto");
                System.out.println("O ano " + ano + " é bisexto e o mes é " + mes + " Dias = " + dia );

            }  else if (((mes.equalsIgnoreCase("setembro")) && dia <= 30)) {

                System.out.println("Dados Correto");
                System.out.println("O ano " + ano + " é bisexto e o mes é " + mes + " Dias = " + dia );

            }  else if (((mes.equalsIgnoreCase("novembro")) && dia <= 30)) {

                System.out.println("Dados Correto");
                System.out.println("O ano " + ano + " é bisexto e o mes é " + mes + " Dias = " + dia );

            }
            else {

                System.out.println("Dia não existe!!!");
            }






        } else {

            sc.nextLine();

            System.out.print("Digite o mes = ");
            String mes = sc.nextLine();
            System.out.println("");

            System.out.print("Digite o dia = ");
            int dia = sc.nextInt();

            if (((mes.equalsIgnoreCase("fervereiro")) && dia <= 28)) {

                System.out.println("Dados Correto");
                System.out.println("O ano " + ano + " não é bisexto e o mes é " + mes + " Dias = " + dia );

            } else if (((mes.equalsIgnoreCase("janeiro")) && dia <= 31)) {

                System.out.println("Dados Correto");
                System.out.println("O ano " + ano + " é bisexto e o mes é " + mes + " Dias = " + dia );

            } else if (((mes.equalsIgnoreCase("março")) && dia <= 31)) {

                System.out.println("Dados Correto");
                System.out.println("O ano " + ano + " é bisexto e o mes é " + mes + " Dias = " + dia );

            }  else if (((mes.equalsIgnoreCase("maio")) && dia <= 31)) {

                System.out.println("Dados Correto");
                System.out.println("O ano " + ano + " é bisexto e o mes é " + mes + " Dias = " + dia );

            }  else if (((mes.equalsIgnoreCase("julho")) && dia <= 31)) {

                System.out.println("Dados Correto");
                System.out.println("O ano " + ano + " é bisexto e o mes é " + mes + " Dias = " + dia );

            }  else if (((mes.equalsIgnoreCase("Agosto")) && dia <= 31)) {

                System.out.println("Dados Correto");
                System.out.println("O ano " + ano + " é bisexto e o mes é " + mes + " Dias = " + dia );

            }  else if (((mes.equalsIgnoreCase("Outubro")) && dia <= 31)) {

                System.out.println("Dados Correto");
                System.out.println("O ano " + ano + " é bisexto e o mes é " + mes + " Dias = " + dia );

            }  else if (((mes.equalsIgnoreCase("Dezembro")) && dia <= 31)) {

                System.out.println("Dados Correto");
                System.out.println("O ano " + ano + " é bisexto e o mes é " + mes + " Dias = " + dia );

            }  else if (((mes.equalsIgnoreCase("abril")) && dia <= 30)) {

                System.out.println("Dados Correto");
                System.out.println("O ano " + ano + " é bisexto e o mes é " + mes + " Dias = " + dia );

            }  else if (((mes.equalsIgnoreCase("junho")) && dia <= 30)) {

                System.out.println("Dados Correto");
                System.out.println("O ano " + ano + " é bisexto e o mes é " + mes + " Dias = " + dia );

            }  else if (((mes.equalsIgnoreCase("setembro")) && dia <= 30)) {

                System.out.println("Dados Correto");
                System.out.println("O ano " + ano + " é bisexto e o mes é " + mes + " Dias = " + dia );

            }  else if (((mes.equalsIgnoreCase("novembro")) && dia <= 30)) {

                System.out.println("Dados Correto");
                System.out.println("O ano " + ano + " é bisexto e o mes é " + mes + " Dias = " + dia );

            }

            else {

                System.out.println("Dia não existe!!!");
            }




        }



    }
}
