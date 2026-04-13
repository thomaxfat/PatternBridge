import java.util.List;

interface Exportador {
    void exportar(String titulo, List<ItemRelatorio> items, double total);
}