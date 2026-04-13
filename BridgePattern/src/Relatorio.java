import java.util.ArrayList;
import java.util.List;

abstract class Relatorio {
    protected Exportador exportador;
    protected List<ItemRelatorio> items;

    public Relatorio(Exportador exportador) {
        this.exportador = exportador;
        this.items = new ArrayList<>();
    }

    public void adicionarItem(ItemRelatorio item) {
        items.add(item);
    }

    protected double calcularTotal(List<ItemRelatorio> itensFiltrados) {
        double total = 0;
        for (ItemRelatorio item : itensFiltrados) {
            total += item.getValor();
        }
        return total;
    }

    protected List<ItemRelatorio> filtrarItensDetalhados(boolean detalhado) {
        if (detalhado) {
            return new ArrayList<>(items);
        } else {
            List<ItemRelatorio> filtrados = new ArrayList<>();
            for (ItemRelatorio item : items) {
                if (item.getValor() >= 100) {
                    filtrados.add(item);
                }
            }
            return filtrados;
        }
    }

    public abstract void gerar(boolean detalhado);
}