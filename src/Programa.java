import java.util.Scanner;

public class Programa {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int opcao;

        do {
            System.out.println("\n=== MENU DE PROGRAMAS ===");
            System.out.println("1 - Múltiplos de 3 entre 1 e 50 (for)");
            System.out.println("2 - Notas de 5 alunos (arrays e for)");
            System.out.println("3 - Altura e sexo de 5 pessoas (arrays e for)");
            System.out.println("4 - Média de números inteiros (while, encerra com -1)");
            System.out.println("5 - Análise de temperaturas dos freezers (while, encerra com 0)");
            System.out.println("0 - Sair");
            System.out.print("Escolha uma opção: ");
            opcao = sc.nextInt();

            switch (opcao) {
                case 1:
                    programa1();
                    break;
                case 2:
                    programa2();
                    break;
                case 3:
                    programa3();
                    break;
                case 4:
                    programa4();
                    break;
                case 5:
                    programa5();
                    break;
                case 0:
                    System.out.println("Encerrando...");
                    break;
                default:
                    System.out.println("Opção inválida.");
            }
        } while (opcao != 0);

        sc.close();
    }

    // Programa 1: múltiplos de 3 entre 1 e 50
    public static void programa1() {
        System.out.println("\nMúltiplos de 3 entre 1 e 50:");
        for (int i = 1; i <= 50; i++) {
            if (i % 3 == 0) {
                System.out.print(i + " ");
            }
        }
        System.out.println();
    }

    // Programa 2: nomes e notas de 5 alunos
    public static void programa2() {
        Scanner sc = new Scanner(System.in);
        String[] nomes = new String[5];
        double[] notas = new double[5];
        int aprovados = 0;

        for (int i = 0; i < 5; i++) {
            System.out.print("Digite o nome do aluno " + (i + 1) + ": ");
            nomes[i] = sc.next();
            System.out.print("Digite a nota de " + nomes[i] + ": ");
            notas[i] = sc.nextDouble();
        }

        System.out.println("\nAlunos aprovados (nota >= 7):");
        for (int i = 0; i < 5; i++) {
            if (notas[i] >= 7) {
                System.out.println(nomes[i] + " - Nota: " + notas[i]);
                aprovados++;
            }
        }

        System.out.println("Total de aprovados: " + aprovados);
    }

    // Programa 3: altura e sexo de 5 pessoas
    public static void programa3() {
        Scanner sc = new Scanner(System.in);
        char[] sexos = new char[5];
        double[] alturas = new double[5];
        double somaAlturas = 0, somaM = 0, somaF = 0;
        int contM = 0, contF = 0;

        for (int i = 0; i < 5; i++) {
            System.out.print("Digite o sexo da pessoa " + (i + 1) + " (M/F): ");
            sexos[i] = sc.next().toUpperCase().charAt(0);
            System.out.print("Digite a altura da pessoa " + (i + 1) + " (em metros): ");
            alturas[i] = sc.nextDouble();

            somaAlturas += alturas[i];
            if (sexos[i] == 'M') {
                somaM += alturas[i];
                contM++;
            } else if (sexos[i] == 'F') {
                somaF += alturas[i];
                contF++;
            }
        }

        double mediaGeral = somaAlturas / 5;
        double mediaM = (contM > 0) ? somaM / contM : 0;
        double mediaF = (contF > 0) ? somaF / contF : 0;

        System.out.printf("\nMédia geral das alturas: %.2f m\n", mediaGeral);
        System.out.printf("Média das alturas dos homens: %.2f m\n", mediaM);
        System.out.printf("Média das alturas das mulheres: %.2f m\n", mediaF);

        if (mediaM > mediaF) {
            System.out.println("Os homens têm maior média de altura.");
        } else if (mediaF > mediaM) {
            System.out.println("As mulheres têm maior média de altura.");
        } else {
            System.out.println("As médias são iguais.");
        }
    }

    // Programa 4: média de números inteiros até digitar -1
    public static void programa4() {
        Scanner sc = new Scanner(System.in);
        int num, soma = 0, cont = 0;

        System.out.println("Digite números inteiros (-1 para encerrar):");
        while (true) {
            num = sc.nextInt();
            if (num == -1) break;
            soma += num;
            cont++;
        }

        if (cont > 0) {
            double media = (double) soma / cont;
            System.out.printf("Média dos números digitados: %.2f\n", media);
        } else {
            System.out.println("Nenhum número válido foi digitado.");
        }
    }

    // Programa 5: análise de temperaturas dos freezers até digitar 0
    public static void programa5() {
        Scanner sc = new Scanner(System.in);
        double temp, soma = 0;
        int cont = 0, adequados = 0, alerta = 0;

        System.out.println("Digite a temperatura dos freezers (0 para encerrar):");
        while (true) {
            temp = sc.nextDouble();
            if (temp == 0) break;
            soma += temp;
            cont++;
            if (temp >= -18 && temp <= -15) {
                adequados++;
            } else {
                alerta++;
            }
        }

        if (cont > 0) {
            double media = soma / cont;
            System.out.println("Freezers em temperatura adequada: " + adequados);
            System.out.println("Freezers em alerta: " + alerta);
            System.out.printf("Média das temperaturas: %.2f °C\n", media);
        } else {
            System.out.println("Nenhuma temperatura registrada.");
        }
    }
}
