import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.List;

public class ProgramasGUI extends JFrame {
    public ProgramasGUI() {
        setTitle("Programas Integrados em Interface Gráfica");
        setSize(700, 500);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JTabbedPane abas = new JTabbedPane();

        abas.addTab("Múltiplos de 3", criaPainelMultiplos());
        abas.addTab("Notas de Alunos", criaPainelNotas());
        abas.addTab("Alturas (M/F)", criaPainelAlturas());
        abas.addTab("Números Inteiros", criaPainelInteiros());
        abas.addTab("Freezers", criaPainelFreezers());

        add(abas);
    }

    // ---- 1) Múltiplos de 3 ----
    private JPanel criaPainelMultiplos() {
        JPanel p = new JPanel(new BorderLayout(10,10));
        p.setBorder(BorderFactory.createEmptyBorder(10,10,10,10));

        JTextArea area = new JTextArea();
        area.setEditable(false);
        JButton btn = new JButton("Mostrar múltiplos de 3 entre 1 e 50");

        btn.addActionListener(e -> {
            StringBuilder sb = new StringBuilder("Múltiplos de 3 entre 1 e 50:\n");
            for (int i = 1; i <= 50; i++) {
                if (i % 3 == 0) sb.append(i).append(" ");
            }
            area.setText(sb.toString());
        });

        p.add(btn, BorderLayout.NORTH);
        p.add(new JScrollPane(area), BorderLayout.CENTER);
        return p;
    }

    // ---- 2) Notas de alunos ----
    private JPanel criaPainelNotas() {
        JPanel p = new JPanel(new BorderLayout(8,8));
        p.setBorder(BorderFactory.createEmptyBorder(10,10,10,10));

        JPanel entradas = new JPanel(new GridLayout(5, 4, 6,6)); // 5 linhas, 4 colunas: Nome | campo | Nota | campo
        JTextField[] nomes = new JTextField[5];
        JTextField[] notas = new JTextField[5];

        for (int i = 0; i < 5; i++) {
            nomes[i] = new JTextField();
            notas[i] = new JTextField();
            entradas.add(new JLabel("Nome aluno " + (i+1) + ":"));
            entradas.add(nomes[i]);
            entradas.add(new JLabel("Nota aluno " + (i+1) + ":"));
            entradas.add(notas[i]);
        }

        JTextArea resultado = new JTextArea();
        resultado.setEditable(false);

        JButton btnCalcular = new JButton("Calcular");
        JButton btnRefazer = new JButton("Refazer cálculo");

        btnCalcular.addActionListener(e -> {
            StringBuilder sb = new StringBuilder("Alunos aprovados (nota >= 7):\n");
            int aprovados = 0;
            for (int i = 0; i < 5; i++) {
                String nome = nomes[i].getText().trim();
                try {
                    double nota = Double.parseDouble(notas[i].getText().trim());
                    if (nota >= 7) {
                        sb.append(nome.isEmpty() ? ("Aluno " + (i+1)) : nome).append(" - ").append(nota).append("\n");
                        aprovados++;
                    }
                } catch (Exception ex) {
                    // se nota inválida, registra mensagem
                    sb.append((nome.isEmpty() ? ("Aluno " + (i+1)) : nome)).append(" - nota inválida\n");
                }
            }
            sb.append("\nTotal de aprovados: ").append(aprovados);
            resultado.setText(sb.toString());
        });

        btnRefazer.addActionListener(e -> {
            for (int i = 0; i < 5; i++) {
                nomes[i].setText("");
                notas[i].setText("");
            }
            resultado.setText("");
        });

        JPanel botoes = new JPanel();
        botoes.add(btnCalcular);
        botoes.add(btnRefazer);

        p.add(entradas, BorderLayout.NORTH);
        p.add(new JScrollPane(resultado), BorderLayout.CENTER);
        p.add(botoes, BorderLayout.SOUTH);
        return p;
    }

    // ---- 3) Alturas com JComboBox para sexo (restaurado + refazer) ----
    private JPanel criaPainelAlturas() {
        JPanel p = new JPanel(new BorderLayout(8,8));
        p.setBorder(BorderFactory.createEmptyBorder(10,10,10,10));

        // Entradas: 5 linhas, cada linha tem: "Pessoa i Sexo:" [combo] "Altura:" [campo]
        JPanel entradas = new JPanel(new GridLayout(5, 4, 6, 6));
        JComboBox<String>[] sexos = new JComboBox[5];
        JTextField[] alturas = new JTextField[5];

        for (int i = 0; i < 5; i++) {
            sexos[i] = new JComboBox<>(new String[] {"M", "F"});
            alturas[i] = new JTextField();
            entradas.add(new JLabel("Pessoa " + (i+1) + " - Sexo:"));
            entradas.add(sexos[i]);
            entradas.add(new JLabel("Altura (m):"));
            entradas.add(alturas[i]);
        }

        JTextArea resultado = new JTextArea();
        resultado.setEditable(false);

        JButton btnCalcular = new JButton("Calcular");
        JButton btnRefazer = new JButton("Refazer cálculo");

        btnCalcular.addActionListener(e -> {
            double somaAlturas = 0.0;
            double somaHomens = 0.0;
            double somaMulheres = 0.0;
            int qtdHomens = 0;
            int qtdMulheres = 0;
            boolean erro = false;

            for (int i = 0; i < 5; i++) {
                String alturaTxt = alturas[i].getText().trim();
                try {
                    double h = Double.parseDouble(alturaTxt);
                    somaAlturas += h;
                    String s = ((String) sexos[i].getSelectedItem()).toUpperCase();
                    if ("M".equals(s)) {
                        somaHomens += h;
                        qtdHomens++;
                    } else if ("F".equals(s)) {
                        somaMulheres += h;
                        qtdMulheres++;
                    } else {
                        // caso improvável, contar como erro (mas combo limita M/F)
                    }
                } catch (Exception ex) {
                    erro = true;
                }
            }

            double mediaGeral = somaAlturas / 5.0; // conforme versão original
            double mediaHomens = qtdHomens > 0 ? somaHomens / qtdHomens : 0;
            double mediaMulheres = qtdMulheres > 0 ? somaMulheres / qtdMulheres : 0;

            StringBuilder sb = new StringBuilder();
            if (erro) sb.append("Algumas entradas de altura não foram reconhecidas (corrija se desejar).\n\n");
            sb.append(String.format("Média geral das alturas: %.3f m\n", mediaGeral));
            sb.append(String.format("Média dos homens: %.3f m\n", mediaHomens));
            sb.append(String.format("Média das mulheres: %.3f m\n", mediaMulheres));

            if (mediaHomens > mediaMulheres) sb.append("Maior média: Homens\n");
            else if (mediaMulheres > mediaHomens) sb.append("Maior média: Mulheres\n");
            else sb.append("Houve empate entre as médias.\n");

            resultado.setText(sb.toString());
        });

        btnRefazer.addActionListener(e -> {
            for (int i = 0; i < 5; i++) {
                alturas[i].setText("");
                sexos[i].setSelectedIndex(0);
            }
            resultado.setText("");
        });

        JPanel botoes = new JPanel();
        botoes.add(btnCalcular);
        botoes.add(btnRefazer);

        p.add(entradas, BorderLayout.NORTH);
        p.add(new JScrollPane(resultado), BorderLayout.CENTER);
        p.add(botoes, BorderLayout.SOUTH);
        return p;
    }

    // ---- 4) Números inteiros: digite -1 para encerrar (sequencial) ----
    private JPanel criaPainelInteiros() {
        JPanel p = new JPanel(new BorderLayout(8,8));
        p.setBorder(BorderFactory.createEmptyBorder(10,10,10,10));

        JLabel labelPrompt = new JLabel("Digite o número 1 (digite -1 para encerrar):");
        JTextField entrada = new JTextField();
        JTextArea area = new JTextArea();
        area.setEditable(false);

        JButton btnAdicionar = new JButton("Adicionar");
        JButton btnRefazer = new JButton("Refazer cálculo");

        List<Integer> lista = new ArrayList<>();
        final int[] contador = {1};

        ActionListener processaEntrada = ev -> {
            String txt = entrada.getText().trim();
            entrada.setText("");
            try {
                int v = Integer.parseInt(txt);
                if (v == -1) {
                    double media = lista.stream().mapToInt(Integer::intValue).average().orElse(0.0);
                    area.append("\nEncerrado. Média dos números: " + media + "\n");
                    entrada.setEditable(false);
                    labelPrompt.setText("Encerrado.");
                } else {
                    lista.add(v);
                    area.append("Número " + contador[0] + ": " + v + "\n");
                    contador[0]++;
                    labelPrompt.setText("Digite o número " + contador[0] + " (digite -1 para encerrar):");
                }
            } catch (NumberFormatException ex) {
                area.append("Entrada inválida (não é inteiro).\n");
            }
        };

        // permitir tanto botão quanto Enter no campo
        entrada.addActionListener(processaEntrada);
        btnAdicionar.addActionListener(processaEntrada);

        btnRefazer.addActionListener(e -> {
            lista.clear();
            contador[0] = 1;
            area.setText("");
            entrada.setText("");
            entrada.setEditable(true);
            labelPrompt.setText("Digite o número 1 (digite -1 para encerrar):");
        });

        JPanel topo = new JPanel(new BorderLayout(6,6));
        topo.add(labelPrompt, BorderLayout.NORTH);
        topo.add(entrada, BorderLayout.CENTER);

        JPanel botoes = new JPanel();
        botoes.add(btnAdicionar);
        botoes.add(btnRefazer);

        p.add(topo, BorderLayout.NORTH);
        p.add(botoes, BorderLayout.CENTER);
        p.add(new JScrollPane(area), BorderLayout.SOUTH);
        return p;
    }

    // ---- 5) Freezers: pergunta sequencial (1º, 2º, 3º...) até digitar 0 ----
    private JPanel criaPainelFreezers() {
        JPanel p = new JPanel(new BorderLayout(8,8));
        p.setBorder(BorderFactory.createEmptyBorder(10,10,10,10));

        JLabel labelPrompt = new JLabel("Digite a temperatura do 1º freezer (Digite 0 para encerrar):");
        JTextField entrada = new JTextField();
        JTextArea area = new JTextArea();
        area.setEditable(false);

        JButton btnAdicionar = new JButton("Adicionar temperatura");
        JButton btnRefazer = new JButton("Refazer cálculo");

        List<Double> temps = new ArrayList<>();
        final int[] contador = {1};

        ActionListener processaEntrada = ev -> {
            String txt = entrada.getText().trim();
            entrada.setText("");
            try {
                double t = Double.parseDouble(txt);
                if (t == 0.0) {
                    // encerrar e mostrar resultados
                    long adequados = temps.stream().filter(x -> x >= -18.0 && x <= -15.0).count();
                    long alerta = temps.size() - adequados;
                    double media = temps.stream().mapToDouble(Double::doubleValue).average().orElse(0.0);

                    StringBuilder sb = new StringBuilder();
                    sb.append("\nEncerrado.\n");
                    sb.append("Freezers em temperatura adequada (-18°C a -15°C): ").append(adequados).append("\n");
                    sb.append("Freezers em alerta (fora do intervalo): ").append(alerta).append("\n");
                    sb.append(String.format("Média das temperaturas registradas: %.3f °C\n", media));

                    area.append(sb.toString());
                    entrada.setEditable(false);
                    labelPrompt.setText("Encerrado.");
                } else {
                    temps.add(t);
                    area.append(String.format("Temperatura do %dº freezer: %.3f °C\n", contador[0], t));
                    contador[0]++;
                    // atualiza prompt para próximo freezer (usa sufixo º corretamente)
                    labelPrompt.setText("Digite a temperatura do " + contador[0] + "º freezer (0 encerra):");
                }
            } catch (NumberFormatException ex) {
                area.append("Entrada inválida (não é número).\n");
            }
        };

        entrada.addActionListener(processaEntrada);
        btnAdicionar.addActionListener(processaEntrada);

        btnRefazer.addActionListener(e -> {
            temps.clear();
            contador[0] = 1;
            area.setText("");
            entrada.setText("");
            entrada.setEditable(true);
            labelPrompt.setText("Digite a temperatura do 1º freezer (0 encerra):");
        });

        JPanel topo = new JPanel(new BorderLayout(6,6));
        topo.add(labelPrompt, BorderLayout.NORTH);
        topo.add(entrada, BorderLayout.CENTER);

        JPanel botoes = new JPanel();
        botoes.add(btnAdicionar);
        botoes.add(btnRefazer);

        p.add(topo, BorderLayout.NORTH);
        p.add(botoes, BorderLayout.CENTER);
        p.add(new JScrollPane(area), BorderLayout.SOUTH);

        return p;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            ProgramasGUI janela = new ProgramasGUI();
            janela.setVisible(true);
        });
    }
}


