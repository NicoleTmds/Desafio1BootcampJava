import java.util.Scanner;

public class ContaTerminal {
    public static void main(String[] args) {
        var scanner = new Scanner(System.in);
        System.out.println("Bem-vindo(a), iremos coletar seus dados.");
        System.out.println("Informe seu nome:");
        var name = scanner.next();
        System.out.println("Informe o número da conta:");
        var count = scanner.nextInt();
        System.out.println("Por favor, digite o número da agência");
        var agency = scanner.next();
        System.out.println("Informe seu saldo");
        var bankBalance = scanner.nextDouble();

        System.out.printf("Olá %s, obrigado por criar uma conta em nosso banco, sua agência é %s, conta %s e seu saldo %s já está disponível para saque", name, agency, count, bankBalance);
    }
}
