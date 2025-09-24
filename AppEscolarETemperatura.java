import java.util.Scanner;

public class AppEscolarETemperatura {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int opcao;

        do {
            // Menu principal
            System.out.println("\n=== MENU PRINCIPAL ===");
            System.out.println("1 - Sistema Escolar");
            System.out.println("2 - Conversor de Temperatura");
            System.out.println("0 - Sair");
            System.out.print("Escolha uma opção: ");
            opcao = scanner.nextInt();

            switch (opcao) {
                case 1:
                    sistemaEscolar(scanner);
                    break;
                case 2:
                    conversorTemperatura(scanner);
                    break;
                case 0:
                    System.out.println("Encerrando o programa...");
                    break;
                default:
                    System.out.println("Opção inválida. Tente novamente.");
            }
        } while (opcao != 0);

        scanner.close();
    }

    // Método do Sistema Escolar
    public static void sistemaEscolar(Scanner scanner) {
        double[] notas = new double[8];
        double[] mediasBimestrais = new double[4];

        System.out.println("\n=== SISTEMA ESCOLAR ===");

        // Entrada das notas
        for (int i = 0; i < 8; i++) {
            do {
                System.out.print("Digite a nota " + (i + 1) + " (0 a 10): ");
                notas[i] = scanner.nextDouble();
                if (notas[i] < 0 || notas[i] > 10) {
                    System.out.println("Nota inválida. Digite entre 0 e 10.");
                }
            } while (notas[i] < 0 || notas[i] > 10);
        }

        // Cálculo das médias bimestrais
        for (int i = 0; i < 4; i++) {
            mediasBimestrais[i] = (notas[i * 2] + notas[i * 2 + 1]) / 2;
        }

        // Cálculo das médias semestrais
        double mediaSemestre1 = (mediasBimestrais[0] + mediasBimestrais[1]) / 2;
        double mediaSemestre2 = (mediasBimestrais[2] + mediasBimestrais[3]) / 2;

        // Cálculo da média final
        double mediaFinal = (mediaSemestre1 + mediaSemestre2) / 2;

        // Exibição dos resultados
        System.out.println("\n=== RESULTADOS ===");
        System.out.printf("1º Bimestre: %.1f%n", mediasBimestrais[0]);
        System.out.printf("2º Bimestre: %.1f%n", mediasBimestrais[1]);
        System.out.printf("1º Semestre: %.1f%n", mediaSemestre1);
        System.out.printf("3º Bimestre: %.1f%n", mediasBimestrais[2]);
        System.out.printf("4º Bimestre: %.1f%n", mediasBimestrais[3]);
        System.out.printf("2º Semestre: %.1f%n", mediaSemestre2);
        System.out.printf("Média Final: %.1f%n", mediaFinal);
    }

    // Método do Conversor de Temperatura
    public static void conversorTemperatura(Scanner scanner) {
        System.out.println("\n=== CONVERSOR DE TEMPERATURA ===");

        double celsius;

        do {
            System.out.print("Digite a temperatura em Celsius (≥ -273.15): ");
            celsius = scanner.nextDouble();
            if (celsius < -273.15) {
                System.out.println("Temperatura inválida. Não pode ser abaixo do zero absoluto (-273.15 °C).");
            }
        } while (celsius < -273.15);

        double fahrenheit = (celsius * 9 / 5) + 32;
        double kelvin = celsius + 273.15;

        System.out.println("\n=== RESULTADOS ===");
        System.out.printf("Temperatura em Celsius: %.2f °C%n", celsius);
        System.out.printf("Temperatura em Fahrenheit: %.2f °F%n", fahrenheit);
        System.out.printf("Temperatura em Kelvin: %.2f K%n", kelvin);
    }
}
