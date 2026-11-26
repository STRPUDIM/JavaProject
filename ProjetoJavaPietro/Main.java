import javax.swing.*;
import java.awt.*;

public class Main extends JFrame {

    private ProdutoDAO produtoDAO;
    private ClienteDAO clienteDAO;

    public Main() {

        produtoDAO = new ProdutoDAO();
        clienteDAO = new ClienteDAO();

        configurarJanela();
        criarTela();
    }

    private void configurarJanela() {

        setTitle("Padaria - Sistema de Vendas");

        setSize(600, 500);

        setDefaultCloseOperation(
                JFrame.EXIT_ON_CLOSE
        );

        setLocationRelativeTo(null);
    }

    private void criarTela() {

        // =========================
        // PAINEL PRINCIPAL
        // =========================

        JPanel painelPrincipal = new JPanel();

        painelPrincipal.setBackground(
                new Color(255, 248, 235)
        );

        painelPrincipal.setLayout(
                new BorderLayout()
        );


        // =========================
        // CABEÇALHO
        // =========================

        JPanel painelCabecalho =
                new JPanel();

        painelCabecalho.setBackground(
                new Color(111, 78, 55)
        );

        painelCabecalho.setLayout(
                new BoxLayout(
                        painelCabecalho,
                        BoxLayout.Y_AXIS
                )
        );


        JLabel titulo =
                new JLabel("🥖 PADARIA");

        titulo.setForeground(Color.WHITE);

        titulo.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        32
                )
        );

        titulo.setAlignmentX(
                Component.CENTER_ALIGNMENT
        );


        JLabel subtitulo =
                new JLabel(
                        "Sistema de Gerenciamento"
                );

        subtitulo.setForeground(
                new Color(255, 235, 205)
        );

        subtitulo.setFont(
                new Font(
                        "Arial",
                        Font.PLAIN,
                        16
                )
        );

        subtitulo.setAlignmentX(
                Component.CENTER_ALIGNMENT
        );


        painelCabecalho.add(
                Box.createVerticalStrut(20)
        );

        painelCabecalho.add(titulo);

        painelCabecalho.add(
                Box.createVerticalStrut(5)
        );

        painelCabecalho.add(subtitulo);

        painelCabecalho.add(
                Box.createVerticalStrut(20)
        );


        // =========================
        // PAINEL DOS BOTÕES
        // =========================

        JPanel painelBotoes =
                new JPanel();

        painelBotoes.setBackground(
                new Color(255, 248, 235)
        );

        painelBotoes.setBorder(
                BorderFactory.createEmptyBorder(
                        30,
                        70,
                        30,
                        70
                )
        );

        painelBotoes.setLayout(
                new GridLayout(
                        5,
                        1,
                        15,
                        15
                )
        );


        JButton btnProdutos =
                criarBotao(
                        "🥖  Cadastro de Produtos"
                );

        JButton btnClientes =
                criarBotao(
                        "👥  Cadastro de Clientes"
                );

        JButton btnEstoque =
                criarBotao(
                        "📦  Controle de Estoque"
                );

        JButton btnVendas =
                criarBotao(
                        "🧾  Vendas"
                );

        JButton btnSair =
                criarBotao(
                        "🚪  Sair"
                );


        painelBotoes.add(btnProdutos);
        painelBotoes.add(btnClientes);
        painelBotoes.add(btnEstoque);
        painelBotoes.add(btnVendas);
        painelBotoes.add(btnSair);


        // =========================
        // AÇÕES DOS BOTÕES
        // =========================

        btnProdutos.addActionListener(e -> {

            TelaProdutos telaProdutos =
                    new TelaProdutos(produtoDAO);

            telaProdutos.setVisible(true);
        });


        btnClientes.addActionListener(e -> {

            TelaClientes telaClientes =
                    new TelaClientes(clienteDAO);

            telaClientes.setVisible(true);
        });


        btnEstoque.addActionListener(e -> {

            TelaEstoque telaEstoque =
                    new TelaEstoque(produtoDAO);

            telaEstoque.setVisible(true);
        });


        btnVendas.addActionListener(e -> {

            TelaVendas telaVendas =
                    new TelaVendas(produtoDAO);

            telaVendas.setVisible(true);
        });


        btnSair.addActionListener(e -> {

            int resposta =
                    JOptionPane.showConfirmDialog(
                            this,
                            "Deseja realmente sair?",
                            "Sair",
                            JOptionPane.YES_NO_OPTION
                    );

            if (resposta ==
                    JOptionPane.YES_OPTION) {

                System.exit(0);
            }
        });


        // =========================
        // RODAPÉ
        // =========================

        JLabel rodape =
                new JLabel(
                        "Sistema de Vendas • Padaria"
                );

        rodape.setHorizontalAlignment(
                SwingConstants.CENTER
        );

        rodape.setForeground(
                new Color(111, 78, 55)
        );

        rodape.setBorder(
                BorderFactory.createEmptyBorder(
                        0,
                        0,
                        15,
                        0
                )
        );


        // =========================
        // MONTAR TELA
        // =========================

        painelPrincipal.add(
                painelCabecalho,
                BorderLayout.NORTH
        );

        painelPrincipal.add(
                painelBotoes,
                BorderLayout.CENTER
        );

        painelPrincipal.add(
                rodape,
                BorderLayout.SOUTH
        );

        add(painelPrincipal);
    }


    // =========================
    // CRIAR BOTÃO PADRÃO
    // =========================

    private JButton criarBotao(
            String texto
    ) {

        JButton botao =
                new JButton(texto);

        botao.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        17
                )
        );

        botao.setForeground(
                new Color(80, 50, 30)
        );

        botao.setBackground(
                new Color(255, 224, 178)
        );

        botao.setFocusPainted(false);

        botao.setBorder(
                BorderFactory.createLineBorder(
                        new Color(180, 130, 80),
                        1
                )
        );

        return botao;
    }


    // =========================
    // MAIN
    // =========================

    public static void main(
            String[] args
    ) {

        SwingUtilities.invokeLater(() -> {

            Main tela =
                    new Main();

            tela.setVisible(true);
        });
    }
}
