import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class TelaEstoque extends JFrame {

    private JTable tabela;
    private DefaultTableModel modeloTabela;

    private JTextField txtQuantidade;

    private ProdutoDAO produtoDAO;

    private Color MARROM = new Color(111, 78, 55);
    private Color BEGE = new Color(255, 248, 235);
    private Color DOURADO = new Color(255, 224, 178);
    private Color VERMELHO_CLARO = new Color(255, 210, 210);

    public TelaEstoque(ProdutoDAO produtoDAO) {

        this.produtoDAO = produtoDAO;

        setTitle("Padaria - Controle de Estoque");
        setSize(800, 550);

        setDefaultCloseOperation(
                JFrame.DISPOSE_ON_CLOSE
        );

        setLocationRelativeTo(null);

        criarTela();
        atualizarTabela();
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

        // =========================
        // CABEÇALHO
        // =========================

        JPanel cabecalho =
                new JPanel(new BorderLayout());

        cabecalho.setBackground(MARROM);

        JLabel titulo =
                new JLabel("📦 Controle de Estoque");

        titulo.setForeground(Color.WHITE);

        titulo.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        25
                )
        );

        cabecalho.add(
                titulo,
                BorderLayout.CENTER
        );

        // =========================
        // TABELA
        // =========================

        modeloTabela =
                new DefaultTableModel(
                        new Object[]{
                                "Código",
                                "Produto",
                                "Categoria",
                                "Preço",
                                "Estoque"
                        },
                        0
                );

        tabela = new JTable(modeloTabela);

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

        tabela.setSelectionBackground(
                DOURADO
        );

        tabela.setSelectionForeground(
                Color.BLACK
        );

        tabela.setAutoCreateRowSorter(true);

        // Destacar estoque baixo
        tabela.setDefaultRenderer(
                Object.class,
                new EstoqueRenderer()
        );

        JScrollPane scrollTabela =
                new JScrollPane(tabela);

        // =========================
        // PAINEL DE CONTROLE
        // =========================

        JPanel painelControle =
                new JPanel();

        painelControle.setBackground(BEGE);

        JLabel labelQuantidade =
                new JLabel("Quantidade:");

        labelQuantidade.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        14
                )
        );

        labelQuantidade.setForeground(MARROM);

        painelControle.add(
                labelQuantidade
        );

        txtQuantidade =
                new JTextField(8);

        painelControle.add(
                txtQuantidade
        );

        JButton btnEntrada =
                criarBotao("Entrada");

        JButton btnSaida =
                criarBotao("Saída");

        painelControle.add(btnEntrada);
        painelControle.add(btnSaida);

        btnEntrada.addActionListener(
                e -> adicionarEstoque()
        );

        btnSaida.addActionListener(
                e -> retirarEstoque()
        );

        // =========================
        // LEGENDA
        // =========================

        JLabel legenda =
                new JLabel(
                        "⚠ Estoque baixo: 5 unidades ou menos"
                );

        legenda.setForeground(
                new Color(150, 40, 40)
        );

        legenda.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        12
                )
        );

        painelControle.add(legenda);

        // =========================
        // MONTAGEM
        // =========================

        painelPrincipal.add(
                cabecalho,
                BorderLayout.NORTH
        );

        painelPrincipal.add(
                scrollTabela,
                BorderLayout.CENTER
        );

        painelPrincipal.add(
                painelControle,
                BorderLayout.SOUTH
        );

        add(painelPrincipal);
    }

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

    private Produto obterProdutoSelecionado() {

        int linha =
                tabela.getSelectedRow();

        if (linha == -1) {

            JOptionPane.showMessageDialog(
                    this,
                    "Selecione um produto na tabela."
            );

            return null;
        }

        int linhaModelo =
                tabela.convertRowIndexToModel(
                        linha
                );

        int codigo =
                Integer.parseInt(
                        modeloTabela
                                .getValueAt(
                                        linhaModelo,
                                        0
                                )
                                .toString()
                );

        return produtoDAO.buscarPorCodigo(
                codigo
        );
    }

    private void adicionarEstoque() {

        Produto produto =
                obterProdutoSelecionado();

        if (produto == null) {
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

            produto.setQuantidadeEstoque(
                    produto.getQuantidadeEstoque()
                            + quantidade
            );

            atualizarTabela();

            txtQuantidade.setText("");

            JOptionPane.showMessageDialog(
                    this,
                    "📦 Entrada realizada com sucesso!"
            );

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Informe uma quantidade válida."
            );
        }
    }

    private void retirarEstoque() {

        Produto produto =
                obterProdutoSelecionado();

        if (produto == null) {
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

            if (quantidade >
                    produto.getQuantidadeEstoque()) {

                JOptionPane.showMessageDialog(
                        this,
                        "❌ Estoque insuficiente."
                );

                return;
            }

            produto.setQuantidadeEstoque(
                    produto.getQuantidadeEstoque()
                            - quantidade
            );

            atualizarTabela();

            txtQuantidade.setText("");

            JOptionPane.showMessageDialog(
                    this,
                    "📦 Saída realizada com sucesso!"
            );

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Informe uma quantidade válida."
            );
        }
    }

    private void atualizarTabela() {

        modeloTabela.setRowCount(0);

        for (Produto produto :
                produtoDAO.listar()) {

            modeloTabela.addRow(
                    new Object[]{
                            produto.getCodigo(),
                            produto.getNome(),
                            produto.getCategoria(),
                            String.format(
                                    "R$ %.2f",
                                    produto.getPreco()
                            ),
                            produto.getQuantidadeEstoque()
                    }
            );
        }
    }

    // =========================
    // RENDERIZADOR DO ESTOQUE
    // =========================

    private class EstoqueRenderer
            extends DefaultTableCellRenderer {

        @Override
        public Component getTableCellRendererComponent(
                JTable table,
                Object value,
                boolean isSelected,
                boolean hasFocus,
                int row,
                int column) {

            Component componente =
                    super.getTableCellRendererComponent(
                            table,
                            value,
                            isSelected,
                            hasFocus,
                            row,
                            column
                    );

            if (!isSelected) {

                int linhaModelo =
                        table.convertRowIndexToModel(
                                row
                        );

                int estoque =
                        Integer.parseInt(
                                modeloTabela
                                        .getValueAt(
                                                linhaModelo,
                                                4
                                        )
                                        .toString()
                        );

                if (estoque <= 5) {

                    componente.setBackground(
                            VERMELHO_CLARO
                    );

                    componente.setForeground(
                            new Color(130, 30, 30)
                    );

                } else {

                    componente.setBackground(
                            Color.WHITE
                    );

                    componente.setForeground(
                            Color.BLACK
                    );
                }

            } else {

                componente.setBackground(
                        DOURADO
                );

                componente.setForeground(
                        Color.BLACK
                );
            }

            return componente;
        }
    }
}
