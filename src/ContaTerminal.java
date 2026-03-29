import java.util.Scanner;
public class ContaTerminal {

    public static void main(String[] args) {

        //todo: numero, agencia, nome do cliente, saldo, tudo isto o cliente deve inserir
        //"Olá [Nome Cliente], obrigado por criar uma conta em nosso banco, sua agência é [Agencia], conta [Numero] e seu saldo [Saldo] já está disponível para saque".

        Scanner input = new Scanner(System.in);

        System.out.println("Insíra o número da conta: ");
        int conta = input.nextInt();

        System.out.println("Insíra o número da agência: ");
        int agencia = input.nextInt();
        //Limpar o \n que o nextint vai gerar
        input.nextLine();

        System.out.println("Insíra o seu nome: ");
        //possibilidade de ler a linha inteira, ou seja pode por o nome inteiro e não apenas uma palavra.
        String nome = input.nextLine();

        System.out.println("Insíra o saldo da em que deseja depositar: ");
        double saldo = input.nextDouble();

        System.out.printf("Olá %s, obrigado por criar uma conta em nosso banco, sua agência é %d, conta %d e seu saldo %.2f já está disponível para saque%n", nome , agencia, conta, saldo);
    }
}
