import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Conversor conversor = new Conversor("cb9aca5c758f87890bedc766");

        while (true) {
            System.out.println("\n=== Conversor de Moedas ===");
            System.out.println("1 - USD → ARS");
            System.out.println("2 - ARS → USD");
            System.out.println("3 - USD → BRL");
            System.out.println("4 - BRL → USD");
            System.out.println("5 - USD → COP");
            System.out.println("6 - COP → USD");
            System.out.println("7 - Sair");
            System.out.print("Escolha uma opção: ");

            int opcao = sc.nextInt();
            if (opcao == 7) {
                System.out.println("Saindo...");
                break;
            }

            System.out.print("Digite o valor a converter: ");
            double amount = sc.nextDouble();

            Moeda base;
            Moeda target;

            switch (opcao) {
                case 1 -> { base = Moeda.USD; target = Moeda.ARS; }
                case 2 -> { base = Moeda.ARS; target = Moeda.USD; }
                case 3 -> { base = Moeda.USD; target = Moeda.BRL; }
                case 4 -> { base = Moeda.BRL; target = Moeda.USD; }
                case 5 -> { base = Moeda.USD; target = Moeda.COP; }
                case 6 -> { base = Moeda.COP; target = Moeda.USD; }
                default -> {
                    System.out.println("Opção inválida!");
                    continue;
                }
            }

            double convertido = conversor.converter(amount, base, target);
            if (convertido >= 0) {
                System.out.printf("%s%.2f → %s%.2f%n",
                        base.getSimbolo(), amount,
                        target.getSimbolo(), convertido);
            } else {
                System.out.println("Erro na conversão!");
            }
        }

        sc.close();
    }
}
