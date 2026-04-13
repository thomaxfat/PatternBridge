import java.util.List;

class ExportadorPDF implements Exportador {
    @Override
    public void exportar(String titulo, List<ItemRelatorio> items, double total) {
        System.out.println("=== EXPORTANDO PDF ===");
        System.out.println("Título: " + titulo);
        System.out.println("Itens:");
        for (ItemRelatorio item : items) {
            System.out.println("- " + item.getDescricao() + " | R$ " + item.getValor());
        }
        System.out.println("Total: R$ " + total);
    }
}