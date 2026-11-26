import java.util.ArrayList;

public class ClienteDAO {

    private ArrayList<Cliente> clientes;

    public ClienteDAO() {
        clientes = new ArrayList<>();
    }

    public void adicionar(Cliente cliente) {
        clientes.add(cliente);
    }

    public ArrayList<Cliente> listar() {
        return clientes;
    }

    public Cliente buscarPorCodigo(int codigo) {

        for (Cliente cliente : clientes) {

            if (cliente.getCodigo() == codigo) {
                return cliente;
            }
        }

        return null;
    }

    public void remover(int codigo) {

        Cliente cliente = buscarPorCodigo(codigo);

        if (cliente != null) {
            clientes.remove(cliente);
        }
    }
}
