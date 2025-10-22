import java.util.Scanner;

public class Desafio {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String user;
        boolean estado = true;
        double saldo;
        String tipoConta;


        System.out.println("Qual seu nome?");
        user = sc.nextLine();
        System.out.println("Qual seu tipo de conta?");
        tipoConta = sc.nextLine();
        System.out.println("Qual seu saldo?");
        saldo = sc.nextDouble();


        System.out.println("----------------------------------");
        System.out.println("Usuário: " + user);
        System.out.println("Tipo de conta: " + tipoConta);
        System.out.println("Saldo: " + saldo);
        System.out.println("----------------------------------");

        while (estado){
            System.out.println("Opções");
            System.out.println("1. Verificar saldo");
            System.out.println("2. Depositar saldo");
            System.out.println("3. Transferência");
            System.out.println("4. Sair");
            System.out.print("");
            System.out.println("Selecione uma opção: ");
            int opcao = sc.nextInt();

            switch (opcao) {

                case 1:
                    System.out.println("----------------------------------");
                    System.out.println("Usuário: " + user);
                    System.out.println("Tipo de conta: " + tipoConta);
                    System.out.println("Saldo: " + saldo);
                    System.out.println("----------------------------------");
                    break;

                case 2:
                    System.out.println("----------------------------------");
                    System.out.println("Qual valor deseja depositar?");
                    double deposito = sc.nextDouble();
                    saldo += deposito;
                    System.out.println("Saldo atual: " + saldo);
                    break;

                case 3:
                    System.out.println("---------------------------------");
                    System.out.println("Qual valor deseja transferir?");
                    double transferir = sc.nextDouble();
                    if (saldo >= transferir) {
                        saldo -= transferir;
                        System.out.println("Transferência realizada!");
                        System.out.println("Saldo atual: " + saldo);
                    } else {
                        System.out.println("Valor da transferência é maior do que o saldo atual");
                    }
                    break;

                case 4:
                    System.out.println("Sistema Finalizado!");
                    estado = false;
                    break;

                default:
                    System.out.println("Opção inválida");
                    break;


            }
        }

    }
}


