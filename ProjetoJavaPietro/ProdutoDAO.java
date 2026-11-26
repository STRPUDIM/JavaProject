import java.io.*;
import java.util.ArrayList;

public class ProdutoDAO {

    private ArrayList<Produto> produtos;

    private static final String ARQUIVO =
            "produtos.dat";

    public ProdutoDAO() {

        produtos = carregar();
    }

    // ==========================================
    // ADICIONAR
    // ==========================================

    public void adicionar(Produto produto) {

        produtos.add(produto);

        salvar();
    }

    // ==========================================
    // LISTAR
    // ==========================================

    public ArrayList<Produto> listar() {

        return produtos;
    }

    // ==========================================
    // BUSCAR POR CÓDIGO
    // ==========================================

    public Produto buscarPorCodigo(int codigo) {

        for (Produto produto : produtos) {

            if (produto.getCodigo() == codigo) {

                return produto;
            }
        }

        return null;
    }

    // ==========================================
    // REMOVER
    // ==========================================

    public void remover(int codigo) {

        Produto produto =
                buscarPorCodigo(codigo);

        if (produto != null) {

            produtos.remove(produto);

            salvar();
        }
    }

    // ==========================================
    // SALVAR
    // ==========================================

    private void salvar() {

        try (
                ObjectOutputStream output =
                        new ObjectOutputStream(
                                new FileOutputStream(ARQUIVO)
                        )
        ) {

            output.writeObject(produtos);

        } catch (IOException e) {

            System.out.println(
                    "Erro ao salvar produtos: "
                    + e.getMessage()
            );
        }
    }

    // ==========================================
    // CARREGAR
    // ==========================================

    @SuppressWarnings("unchecked")
    private ArrayList<Produto> carregar() {

        File arquivo =
                new File(ARQUIVO);

        // Se ainda não existe arquivo,
        // começa com uma lista vazia.

        if (!arquivo.exists()) {

            return new ArrayList<>();
        }

        try (
                ObjectInputStream input =
                        new ObjectInputStream(
                                new FileInputStream(ARQUIVO)
                        )
        ) {

            return (ArrayList<Produto>)
                    input.readObject();

        } catch (
                IOException |
                ClassNotFoundException e
        ) {

            System.out.println(
                    "Erro ao carregar produtos: "
                    + e.getMessage()
            );

            return new ArrayList<>();
        }
    }

    // ==========================================
    // SALVAR ALTERAÇÕES
    // ==========================================

    public void salvarAlteracoes() {

        salvar();
    }
}
