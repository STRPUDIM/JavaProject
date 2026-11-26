import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class TelaProdutos extends JFrame {

    private JTextField txtCodigo;
    private JTextField txtNome;
    private JTextField txtCategoria;
    private JTextField txtPreco;
    private JTextField txtEstoque;

    private JTable tabela;
    private DefaultTableModel modeloTabela;

    private ProdutoDAO produtoDAO;

    private final Color MARROM = new Color(111, 78, 55);
    private final Color BEGE = new Color(255, 248, 235);
    private final Color DOURADO = new Color(255, 224, 178);

    public TelaProdutos(ProdutoDAO produtoDAO) {

        this.produtoDAO = produtoDAO;

        setTitle("Padaria - Cadastro de Produtos");
        setSize(850, 600);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        criarTela();
        atualizarTabela();
    }

    private void criarTela() {

        JPanel painelPrincipal = new JPanel(
                new BorderLayout(10, 10)
        );

        painelPrincipal.setBackground(BEGE);

        painelPrincipal.setBorder(
                BorderFactory.createEmptyBorder(
                        10, 10, 10, 10
                )
        );

        // =========================
        // CABEÇALHO
        // =========================

        JPanel cabecalho = new JPanel(
                new BorderLayout()
        );

        cabecalho.setBackground(MARROM);

        JLabel titulo = new JLabel(
                "🥖 Cadastro de Produtos"
        );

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

        // =========================
        // PAINEL DOS CAMPOS
        // =========================

        JPanel painelCampos = new JPanel(
                new GridLayout(5, 2, 8, 8)
        );

        painelCampos.setBackground(BEGE);

        painelCampos.add(
                criarLabel("Código:")
        );

        txtCodigo = new JTextField();
        painelCampos.add(txtCodigo);

        painelCampos.add(
                criarLabel("Nome do produto:")
        );

        txtNome = new JTextField();
        painelCampos.add(txtNome);

        painelCampos.add(
                criarLabel("Categoria:")
        );

        txtCategoria = new JTextField();
        painelCampos.add(txtCategoria);

        painelCampos.add(
                criarLabel("Preço:")
        );

        txtPreco = new JTextField();
        painelCampos.add(txtPreco);

        painelCampos.add(
                criarLabel("Quantidade em estoque:")
        );

        txtEstoque = new JTextField();
        painelCampos.add(txtEstoque);

        // =========================
        // BOTÕES
        // =========================

        JButton btnAdicionar =
                criarBotao("Adicionar");

        JButton btnEditar =
                criarBotao("Editar");

        JButton btnExcluir =
                criarBotao("Excluir");

        JButton btnLimpar =
                criarBotao("Limpar");

        btnAdicionar.addActionListener(
                e -> adicionarProduto()
        );

        btnEditar.addActionListener(
                e -> editarProduto()
        );

        btnExcluir.addActionListener(
                e -> excluirProduto()
        );

        btnLimpar.addActionListener(
                e -> limparCampos()
        );

        JPanel painelBotoes = new JPanel();

        painelBotoes.setBackground(BEGE);

        painelBotoes.add(btnAdicionar);
        painelBotoes.add(btnEditar);
        painelBotoes.add(btnExcluir);
        painelBotoes.add(btnLimpar);

        // =========================
        // FORMULÁRIO
        // =========================

        JPanel painelFormulario = new JPanel(
                new BorderLayout(10, 10)
        );

        painelFormulario.setBackground(BEGE);

        painelFormulario.setBorder(
                BorderFactory.createEmptyBorder(
                        10, 0, 10, 0
                )
        );

        painelFormulario.add(
                painelCampos,
                BorderLayout.CENTER
        );

        painelFormulario.add(
                painelBotoes,
                BorderLayout.SOUTH
        );

        // =========================
        // TABELA
        // =========================

        modeloTabela = new DefaultTableModel(
                new Object[]{
                        "Código",
                        "Nome",
                        "Categoria",
                        "Preço",
                        "Estoque"
                },
                0
        );

        tabela = new JTable(modeloTabela);

        tabela.setRowHeight(28);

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

        tabela.getSelectionModel()
                .addListSelectionListener(e -> {

                    if (!e.getValueIsAdjusting()) {
                        preencherCampos();
                    }
                });

        JScrollPane scrollTabela =
                new JScrollPane(tabela);

        // =========================
        // MONTAGEM CORRETA
        // =========================

        painelPrincipal.add(
                cabecalho,
                BorderLayout.NORTH
        );

        // Formulário fica no NORTE
        painelPrincipal.add(
                painelFormulario,
                BorderLayout.CENTER
        );

        // Tabela fica no SOUTH com tamanho definido
        scrollTabela.setPreferredSize(
                new Dimension(800, 260)
        );

        painelPrincipal.add(
                scrollTabela,
                BorderLayout.SOUTH
        );

        add(painelPrincipal);
    }

    private JLabel criarLabel(String texto) {

        JLabel label = new JLabel(texto);

        label.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        14
                )
        );

        label.setForeground(MARROM);

        return label;
    }

    private JButton criarBotao(String texto) {

        JButton botao = new JButton(texto);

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

    private void adicionarProduto() {

        try {

            int codigo = Integer.parseInt(
                    txtCodigo.getText()
            );

            String nome = txtNome.getText();
            String categoria = txtCategoria.getText();

            double preco = Double.parseDouble(
                    txtPreco.getText().replace(",", ".")
            );

            int estoque = Integer.parseInt(
                    txtEstoque.getText()
            );

            if (produtoDAO.buscarPorCodigo(codigo)
                    != null) {

                JOptionPane.showMessageDialog(
                        this,
                        "Já existe um produto com esse código."
                );

                return;
            }

            if (nome.trim().isEmpty()) {

                JOptionPane.showMessageDialog(
                        this,
                        "Informe o nome do produto."
                );

                return;
            }

            if (preco < 0) {

                JOptionPane.showMessageDialog(
                        this,
                        "O preço não pode ser negativo."
                );

                return;
            }

            if (estoque < 0) {

                JOptionPane.showMessageDialog(
                        this,
                        "O estoque não pode ser negativo."
                );

                return;
            }

            Produto produto = new Produto(
                    codigo,
                    nome,
                    categoria,
                    preco,
                    estoque
            );

            produtoDAO.adicionar(produto);

            atualizarTabela();
            limparCampos();

            JOptionPane.showMessageDialog(
                    this,
                    "🥖 Produto cadastrado com sucesso!"
            );

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Verifique os campos numéricos.\n\n" +
                    "Código e estoque devem ser números.\n" +
                    "Preço pode ser, por exemplo, 5,50."
            );
        }
    }

    private void editarProduto() {

        try {

            int codigo = Integer.parseInt(
                    txtCodigo.getText()
            );

            Produto produto =
                    produtoDAO.buscarPorCodigo(codigo);

            if (produto == null) {

                JOptionPane.showMessageDialog(
                        this,
                        "Produto não encontrado."
                );

                return;
            }

            produto.setNome(
                    txtNome.getText()
            );

            produto.setCategoria(
                    txtCategoria.getText()
            );

            produto.setPreco(
                    Double.parseDouble(
                            txtPreco.getText()
                                    .replace(",", ".")
                    )
            );

            produto.setQuantidadeEstoque(
                    Integer.parseInt(
                            txtEstoque.getText()
                    )
            );

            atualizarTabela();
            limparCampos();

            JOptionPane.showMessageDialog(
                    this,
                    "Produto alterado com sucesso!"
            );

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Digite valores numéricos válidos."
            );
        }
    }

    private void excluirProduto() {

        try {

            int codigo = Integer.parseInt(
                    txtCodigo.getText()
            );

            Produto produto =
                    produtoDAO.buscarPorCodigo(codigo);

            if (produto == null) {

                JOptionPane.showMessageDialog(
                        this,
                        "Produto não encontrado."
                );

                return;
            }

            int resposta =
                    JOptionPane.showConfirmDialog(
                            this,
                            "Deseja realmente excluir este produto?",
                            "Confirmar exclusão",
                            JOptionPane.YES_NO_OPTION
                    );

            if (resposta ==
                    JOptionPane.YES_OPTION) {

                produtoDAO.remover(codigo);

                atualizarTabela();
                limparCampos();

                JOptionPane.showMessageDialog(
                        this,
                        "Produto excluído com sucesso!"
                );
            }

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Informe um código válido."
            );
        }
    }

    private void preencherCampos() {

        int linha = tabela.getSelectedRow();

        if (linha >= 0) {

            int linhaModelo =
                    tabela.convertRowIndexToModel(
                            linha
                    );

            txtCodigo.setText(
                    modeloTabela
                            .getValueAt(
                                    linhaModelo, 0
                            )
                            .toString()
            );

            txtNome.setText(
                    modeloTabela
                            .getValueAt(
                                    linhaModelo, 1
                            )
                            .toString()
            );

            txtCategoria.setText(
                    modeloTabela
                            .getValueAt(
                                    linhaModelo, 2
                            )
                            .toString()
            );

            txtPreco.setText(
                    modeloTabela
                            .getValueAt(
                                    linhaModelo, 3
                            )
                            .toString()
                            .replace("R$ ", "")
                            .replace(",", ".")
            );

            txtEstoque.setText(
                    modeloTabela
                            .getValueAt(
                                    linhaModelo, 4
                            )
                            .toString()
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

    private void limparCampos() {

        txtCodigo.setText("");
        txtNome.setText("");
        txtCategoria.setText("");
        txtPreco.setText("");
        txtEstoque.setText("");

        tabela.clearSelection();

        txtCodigo.requestFocus();
    }
}
