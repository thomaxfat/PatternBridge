import java.util.List;

class ExportadorExcel implements Exportador {
    @Override
    public void exportar(String titulo, List<ItemRelatorio> items, double total) {
        System.out.println("=== EXPORTANDO EXCEL ===");
        System.out.println("[" + titulo + "]");
        for (ItemRelatorio item : items) {
            System.out.println(item.getDescricao() + " | R$ " + item.getValor());
        }
        System.out.println("TOTAL: " + total);
    }
}