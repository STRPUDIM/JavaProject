import java.util.ArrayList;

public class Venda {

    private ArrayList<ItemVenda> itens;

    private Cliente cliente;

    public Venda() {

        itens = new ArrayList<>();
    }

    public void adicionarItem(ItemVenda item) {

        itens.add(item);
    }

    public void removerItem(ItemVenda item) {

        itens.remove(item);
    }

    public ArrayList<ItemVenda> getItens() {

        return itens;
    }

    public double calcularTotal() {

        double total = 0;

        for (ItemVenda item : itens) {

            total += item.getSubtotal();
        }

        return total;
    }

    public Cliente getCliente() {

        return cliente;
    }

    public void setCliente(Cliente cliente) {

        this.cliente = cliente;
    }
}
