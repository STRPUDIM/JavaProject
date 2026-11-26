import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class TelaClientes extends JFrame {

    private JTextField txtCodigo;
    private JTextField txtNome;
    private JTextField txtTelefone;

    private JTable tabela;
    private DefaultTableModel modeloTabela;

    private ClienteDAO clienteDAO;

    private Color MARROM = new Color(111, 78, 55);
    private Color BEGE = new Color(255, 248, 235);
    private Color DOURADO = new Color(255, 224, 178);

    public TelaClientes(ClienteDAO clienteDAO) {

        this.clienteDAO = clienteDAO;

        setTitle("Padaria - Cadastro de Clientes");
        setSize(750, 550);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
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

        // CABEÇALHO

        JPanel cabecalho =
                new JPanel(new BorderLayout());

        cabecalho.setBackground(MARROM);

        JLabel titulo =
                new JLabel("👥 Cadastro de Clientes");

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

        // CAMPOS

        JPanel painelCampos =
                new JPanel(
                        new GridLayout(3, 2, 8, 8)
                );

        painelCampos.setBackground(BEGE);

        painelCampos.add(
                criarLabel("Código:")
        );

        txtCodigo = new JTextField();
        painelCampos.add(txtCodigo);

        painelCampos.add(
                criarLabel("Nome:")
        );

        txtNome = new JTextField();
        painelCampos.add(txtNome);

        painelCampos.add(
                criarLabel("Telefone:")
        );

        txtTelefone = new JTextField();
        painelCampos.add(txtTelefone);

        // BOTÕES

        JButton btnAdicionar =
                criarBotao("Adicionar");

        JButton btnEditar =
                criarBotao("Editar");

        JButton btnExcluir =
                criarBotao("Excluir");

        JButton btnLimpar =
                criarBotao("Limpar");

        btnAdicionar.addActionListener(
                e -> adicionarCliente()
        );

        btnEditar.addActionListener(
                e -> editarCliente()
        );

        btnExcluir.addActionListener(
                e -> excluirCliente()
        );

        btnLimpar.addActionListener(
                e -> limparCampos()
        );

        JPanel painelBotoes =
                new JPanel();

        painelBotoes.setBackground(BEGE);

        painelBotoes.add(btnAdicionar);
        painelBotoes.add(btnEditar);
        painelBotoes.add(btnExcluir);
        painelBotoes.add(btnLimpar);

        JPanel painelFormulario =
                new JPanel(
                        new BorderLayout(10, 10)
                );

        painelFormulario.setBackground(BEGE);

        painelFormulario.add(
                painelCampos,
                BorderLayout.CENTER
        );

        painelFormulario.add(
                painelBotoes,
                BorderLayout.SOUTH
        );

        // TABELA

        modeloTabela =
                new DefaultTableModel(
                        new Object[]{
                                "Código",
                                "Nome",
                                "Telefone"
                        },
                        0
                );

        tabela =
                new JTable(modeloTabela);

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

                scrollTabela.setPreferredSize(
        new Dimension(700, 260)
);

        // MONTAR TELA

    painelPrincipal.add(
        cabecalho,
        BorderLayout.NORTH
);

painelPrincipal.add(
        painelFormulario,
        BorderLayout.CENTER
);

scrollTabela.setPreferredSize(
        new Dimension(700, 260)
);

painelPrincipal.add(
        scrollTabela,
        BorderLayout.SOUTH
);

add(painelPrincipal);

    }

    private JLabel criarLabel(String texto) {

        JLabel label =
                new JLabel(texto);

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

    private void adicionarCliente() {

        try {

            int codigo =
                    Integer.parseInt(
                            txtCodigo.getText()
                    );

            String nome =
                    txtNome.getText();

            String telefone =
                    txtTelefone.getText();

            if (clienteDAO.buscarPorCodigo(codigo)
                    != null) {

                JOptionPane.showMessageDialog(
                        this,
                        "Já existe um cliente com esse código."
                );

                return;
            }

            Cliente cliente =
                    new Cliente(
                            codigo,
                            nome,
                            telefone
                    );

            clienteDAO.adicionar(cliente);

            atualizarTabela();
            limparCampos();

            JOptionPane.showMessageDialog(
                    this,
                    "👥 Cliente cadastrado com sucesso!"
            );

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(
                    this,
                    "O código deve ser um número válido."
            );
        }
    }

    private void editarCliente() {

        try {

            int codigo =
                    Integer.parseInt(
                            txtCodigo.getText()
                    );

            Cliente cliente =
                    clienteDAO.buscarPorCodigo(codigo);

            if (cliente == null) {

                JOptionPane.showMessageDialog(
                        this,
                        "Cliente não encontrado."
                );

                return;
            }

            cliente.setNome(
                    txtNome.getText()
            );

            cliente.setTelefone(
                    txtTelefone.getText()
            );

            atualizarTabela();
            limparCampos();

            JOptionPane.showMessageDialog(
                    this,
                    "Cliente alterado com sucesso!"
            );

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Informe um código válido."
            );
        }
    }

    private void excluirCliente() {

        try {

            int codigo =
                    Integer.parseInt(
                            txtCodigo.getText()
                    );

            Cliente cliente =
                    clienteDAO.buscarPorCodigo(codigo);

            if (cliente == null) {

                JOptionPane.showMessageDialog(
                        this,
                        "Cliente não encontrado."
                );

                return;
            }

            int resposta =
                    JOptionPane.showConfirmDialog(
                            this,
                            "Deseja realmente excluir este cliente?",
                            "Confirmar exclusão",
                            JOptionPane.YES_NO_OPTION
                    );

            if (resposta ==
                    JOptionPane.YES_OPTION) {

                clienteDAO.remover(codigo);

                atualizarTabela();
                limparCampos();

                JOptionPane.showMessageDialog(
                        this,
                        "Cliente excluído com sucesso!"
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

        int linha =
                tabela.getSelectedRow();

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

            txtTelefone.setText(
                    modeloTabela
                            .getValueAt(
                                    linhaModelo, 2
                            )
                            .toString()
            );
        }
    }

    private void atualizarTabela() {

        modeloTabela.setRowCount(0);

        for (Cliente cliente :
                clienteDAO.listar()) {

            modeloTabela.addRow(
                    new Object[]{
                            cliente.getCodigo(),
                            cliente.getNome(),
                            cliente.getTelefone()
                    }
            );
        }
    }

    private void limparCampos() {

        txtCodigo.setText("");
        txtNome.setText("");
        txtTelefone.setText("");

        tabela.clearSelection();

        txtCodigo.requestFocus();
    }
}
