import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Boas-vindas
        System.out.println("Seja bem-vindo(a) ao sistema!");
        System.out.println();

        // Entrada de dados
        System.out.print("Digite seu nome completo: ");
        String nomeCompleto = scanner.nextLine();

        System.out.print("Digite seu CPF: ");
        String cpf = scanner.nextLine();

        System.out.print("Digite sua idade: ");
        int idade = scanner.nextInt();

        System.out.print("Digite seu peso: ");
        double peso = scanner.nextDouble();

        System.out.print("Digite sua altura: ");
        double altura = scanner.nextDouble();

        scanner.nextLine(); // limpa o ENTER pendente

        System.out.print("Digite seu estado civil: ");
        String estadoCivil = scanner.nextLine();

        // Saída de dados
        System.out.println();
        System.out.println("===== DADOS CADASTRADOS =====");
        System.out.println("Nome completo: " + nomeCompleto);
        System.out.println("CPF: " + cpf);
        System.out.println("Idade: " + idade + " anos");
        System.out.println("Peso: " + peso + " kg");
        System.out.println("Altura: " + altura + " m");
        System.out.println("Estado civil: " + estadoCivil);

        scanner.close();
    }
}