import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class TelaVendas extends JFrame {

    private ProdutoDAO produtoDAO;
    private Venda venda;

    private JComboBox<Produto> comboProdutos;
    private JTextField txtQuantidade;

    private JTable tabela;
    private DefaultTableModel modeloTabela;

    private JLabel lblTotal;

    private final Color MARROM = new Color(111, 78, 55);
    private final Color BEGE = new Color(255, 248, 235);
    private final Color DOURADO = new Color(255, 224, 178);

    public TelaVendas(ProdutoDAO produtoDAO) {

        this.produtoDAO = produtoDAO;
        this.venda = new Venda();

        setTitle("Padaria - Vendas");
        setSize(850, 600);

        setDefaultCloseOperation(
                JFrame.DISPOSE_ON_CLOSE
        );

        setLocationRelativeTo(null);

        criarTela();
        carregarProdutos();
    }

    private void criarTela() {

        JPanel painelPrincipal =
                new JPanel(new BorderLayout(10, 10));

        painelPrincipal.setBackground(BEGE);

        painelPrincipal.setBorder(
                BorderFactory.createEmptyBorder(
                        10, 10, 10, 10
                )
        );

        // =================================
        // CABEÇALHO
        // =================================

        JPanel cabecalho =
                new JPanel(new BorderLayout());

        cabecalho.setBackground(MARROM);

        JLabel titulo =
                new JLabel("🧾 Vendas da Padaria");

        titulo.setForeground(Color.WHITE);

        titulo.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        25
                )
        );

        titulo.setBorder(
                BorderFactory.createEmptyBorder(
                        8, 10, 8, 10
                )
        );

        cabecalho.add(
                titulo,
                BorderLayout.CENTER
        );

        // =================================
        // PAINEL DE VENDA
        // =================================

        JPanel painelVenda =
                new JPanel(new GridBagLayout());

        painelVenda.setBackground(BEGE);

        GridBagConstraints gbc =
                new GridBagConstraints();

        gbc.insets =
                new Insets(5, 5, 5, 5);

        gbc.fill =
                GridBagConstraints.HORIZONTAL;

        // Produto

        JLabel lblProduto =
                criarLabel("Produto:");

        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.weightx = 0;

        painelVenda.add(
                lblProduto,
                gbc
        );

        comboProdutos =
                new JComboBox<>();

        gbc.gridx = 1;
        gbc.gridy = 0;
        gbc.weightx = 1;

        painelVenda.add(
                comboProdutos,
                gbc
        );

        // Quantidade

        JLabel lblQuantidade =
                criarLabel("Quantidade:");

        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.weightx = 0;

        painelVenda.add(
                lblQuantidade,
                gbc
        );

        txtQuantidade =
                new JTextField();

        gbc.gridx = 1;
        gbc.gridy = 1;
        gbc.weightx = 1;

        painelVenda.add(
                txtQuantidade,
                gbc
        );

        // Botão adicionar

        JButton btnAdicionar =
                criarBotao("➕ Adicionar Produto");

        gbc.gridx = 2;
        gbc.gridy = 0;
        gbc.gridheight = 2;
        gbc.weightx = 0;

        painelVenda.add(
                btnAdicionar,
                gbc
        );

        btnAdicionar.addActionListener(
                e -> adicionarProduto()
        );

        // =================================
        // TABELA
        // =================================

        modeloTabela =
                new DefaultTableModel(
                        new Object[]{
                                "Código",
                                "Produto",
                                "Preço",
                                "Quantidade",
                                "Subtotal"
                        },
                        0
                );

        tabela =
                new JTable(modeloTabela);

        tabela.setRowHeight(30);

        tabela.setFont(
                new Font(
                        "Arial",
                        Font.PLAIN,
                        14
                )
        );

        tabela.getTableHeader().setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        14
                )
        );

        tabela.getTableHeader().setBackground(
                MARROM
        );

        tabela.getTableHeader().setForeground(
                Color.WHITE
        );

        tabela.setSelectionBackground(DOURADO);
        tabela.setSelectionForeground(Color.BLACK);

        JScrollPane scrollTabela =
                new JScrollPane(tabela);

        scrollTabela.setPreferredSize(
                new Dimension(800, 280)
        );

        // =================================
        // PAINEL INFERIOR
        // =================================

        JPanel painelInferior =
                new JPanel(new BorderLayout());

        painelInferior.setBackground(BEGE);

        lblTotal =
                new JLabel("TOTAL: R$ 0,00");

        lblTotal.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        24
                )
        );

        lblTotal.setForeground(MARROM);

        lblTotal.setBorder(
                BorderFactory.createEmptyBorder(
                        10, 10, 10, 10
                )
        );

        JButton btnRemover =
                criarBotao("❌ Remover Item");

        JButton btnFinalizar =
                criarBotao("💰 Finalizar Venda");

        btnFinalizar.setBackground(
                new Color(160, 210, 160)
        );

        btnFinalizar.setForeground(
                new Color(30, 80, 30)
        );

        JPanel painelBotoes =
                new JPanel();

        painelBotoes.setBackground(BEGE);

        painelBotoes.add(btnRemover);
        painelBotoes.add(btnFinalizar);

        btnRemover.addActionListener(
                e -> removerItem()
        );

        btnFinalizar.addActionListener(
                e -> finalizarVenda()
        );

        painelInferior.add(
                lblTotal,
                BorderLayout.WEST
        );

        painelInferior.add(
                painelBotoes,
                BorderLayout.EAST
        );

        // =================================
        // CENTRO
        // =================================

        JPanel centro =
                new JPanel(new BorderLayout());

        centro.setBackground(BEGE);

        centro.add(
                painelVenda,
                BorderLayout.NORTH
        );

        centro.add(
                scrollTabela,
                BorderLayout.CENTER
        );

        // =================================
        // MONTAGEM DA TELA
        // =================================

        painelPrincipal.add(
                cabecalho,
                BorderLayout.NORTH
        );

        painelPrincipal.add(
                centro,
                BorderLayout.CENTER
        );

        painelPrincipal.add(
                painelInferior,
                BorderLayout.SOUTH
        );

        add(painelPrincipal);
    }

    // =================================
    // LABEL
    // =================================

    private JLabel criarLabel(String texto) {

        JLabel label =
                new JLabel(texto);

        label.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        15
                )
        );

        label.setForeground(MARROM);

        return label;
    }

    // =================================
    // BOTÃO
    // =================================

    private JButton criarBotao(String texto) {

        JButton botao =
                new JButton(texto);

        botao.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        14
                )
        );

        botao.setBackground(DOURADO);

        botao.setForeground(
                new Color(80, 50, 30)
        );

        botao.setFocusPainted(false);

        return botao;
    }

    // =================================
    // CARREGAR PRODUTOS
    // =================================

    private void carregarProdutos() {

        comboProdutos.removeAllItems();

        for (Produto produto :
                produtoDAO.listar()) {

            // Só mostra produtos com estoque
            if (produto.getQuantidadeEstoque() > 0) {

                comboProdutos.addItem(produto);
            }
        }
    }

    // =================================
    // ADICIONAR PRODUTO
    // =================================

    private void adicionarProduto() {

        Produto produto =
                (Produto) comboProdutos.getSelectedItem();

        if (produto == null) {

            JOptionPane.showMessageDialog(
                    this,
                    "Não existem produtos disponíveis no estoque."
            );

            return;
        }

        try {

            int quantidade =
                    Integer.parseInt(
                            txtQuantidade.getText()
                    );

            if (quantidade <= 0) {

                JOptionPane.showMessageDialog(
                        this,
                        "Informe uma quantidade maior que zero."
                );

                return;
            }

            // Verifica estoque

            if (quantidade >
                    produto.getQuantidadeEstoque()) {

                JOptionPane.showMessageDialog(
                        this,
                        "Estoque insuficiente.\n\n" +
                        "Estoque disponível: "
                        + produto.getQuantidadeEstoque()
                );

                return;
            }

            // Cria o item da venda

            ItemVenda item =
                    new ItemVenda(
                            produto,
                            quantidade
                    );

            venda.adicionarItem(item);

            // Diminui o estoque

            produto.setQuantidadeEstoque(
                    produto.getQuantidadeEstoque()
                            - quantidade
            );

            atualizarTabela();
            atualizarTotal();

            txtQuantidade.setText("");

            // Atualiza os produtos disponíveis

            carregarProdutos();

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Informe uma quantidade válida."
            );
        }
    }

    // =================================
    // REMOVER ITEM
    // =================================

    private void removerItem() {

        int linha =
                tabela.getSelectedRow();

        if (linha == -1) {

            JOptionPane.showMessageDialog(
                    this,
                    "Selecione um item da venda."
            );

            return;
        }

        int linhaModelo =
                tabela.convertRowIndexToModel(
                        linha
                );

        ItemVenda item =
                venda.getItens()
                        .get(linhaModelo);

        // Devolve ao estoque

        Produto produto =
                item.getProduto();

        produto.setQuantidadeEstoque(
                produto.getQuantidadeEstoque()
                        + item.getQuantidade()
        );

        venda.removerItem(item);

        atualizarTabela();
        atualizarTotal();
        carregarProdutos();
    }

    // =================================
    // ATUALIZAR TABELA
    // =================================

    private void atualizarTabela() {

        modeloTabela.setRowCount(0);

        for (ItemVenda item :
                venda.getItens()) {

            modeloTabela.addRow(
                    new Object[]{

                            item.getProduto()
                                    .getCodigo(),

                            item.getProduto()
                                    .getNome(),

                            String.format(
                                    "R$ %.2f",
                                    item.getProduto()
                                            .getPreco()
                            ),

                            item.getQuantidade(),

                            String.format(
                                    "R$ %.2f",
                                    item.getSubtotal()
                            )
                    }
            );
        }
    }

    // =================================
    // ATUALIZAR TOTAL
    // =================================

    private void atualizarTotal() {

        double total =
                venda.calcularTotal();

        lblTotal.setText(
                String.format(
                        "TOTAL: R$ %.2f",
                        total
                )
        );
    }

    // =================================
    // FINALIZAR VENDA
    // =================================

    private void finalizarVenda() {

        if (venda.getItens().isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Adicione pelo menos um produto à venda."
            );

            return;
        }

        double total =
                venda.calcularTotal();

        int resposta =
                JOptionPane.showConfirmDialog(
                        this,

                        String.format(
                                "Confirmar venda?\n\n" +
                                "TOTAL: R$ %.2f",
                                total
                        ),

                        "Finalizar Venda",

                        JOptionPane.YES_NO_OPTION
                );

        if (resposta ==
                JOptionPane.YES_OPTION) {

            JOptionPane.showMessageDialog(
                    this,

                    String.format(
                            "🥖 Venda realizada com sucesso!\n\n" +
                            "TOTAL: R$ %.2f",
                            total
                    )
            );

            venda = new Venda();

            atualizarTabela();
            atualizarTotal();
            carregarProdutos();

            txtQuantidade.setText("");
        }
    }
}
