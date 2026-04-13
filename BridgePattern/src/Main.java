
public class Main {
        public static void main(String[] args) {

                ItemRelatorio itemA = new ItemRelatorio("Produto A", 50);
                ItemRelatorio itemB = new ItemRelatorio("Produto B", 200);
                ItemRelatorio itemC = new ItemRelatorio("Produto C", 150);

                System.out.println();

                System.out.println("--- Cenário 1: Financeiro / PDF / Simples ---");
                Relatorio relatorioFinanceiroPDF = new RelatorioFinanceiro(new ExportadorPDF());
                relatorioFinanceiroPDF.adicionarItem(itemA);
                relatorioFinanceiroPDF.adicionarItem(itemB);
                relatorioFinanceiroPDF.adicionarItem(itemC);
                relatorioFinanceiroPDF.gerar(false);
                System.out.println();

                System.out.println("--- Cenário 2: Financeiro / Excel / Detalhado ---");
                Relatorio relatorioFinanceiroExcel = new RelatorioFinanceiro(new ExportadorExcel());
                relatorioFinanceiroExcel.adicionarItem(itemA);
                relatorioFinanceiroExcel.adicionarItem(itemB);
                relatorioFinanceiroExcel.adicionarItem(itemC);
                relatorioFinanceiroExcel.gerar(true);
                System.out.println();

                System.out.println("--- Cenário 3: Vendas / PDF / Detalhado ---");
                Relatorio relatorioVendasPDF = new RelatorioVendas(new ExportadorPDF());
                relatorioVendasPDF.adicionarItem(itemA);
                relatorioVendasPDF.adicionarItem(itemB);
                relatorioVendasPDF.adicionarItem(itemC);
                relatorioVendasPDF.gerar(true);
                System.out.println();

                System.out.println("--- Cenário 4: Vendas / Excel / Simples ---");
                Relatorio relatorioVendasExcel = new RelatorioVendas(new ExportadorExcel());
                relatorioVendasExcel.adicionarItem(itemA);
                relatorioVendasExcel.adicionarItem(itemB);
                relatorioVendasExcel.adicionarItem(itemC);
                relatorioVendasExcel.gerar(false);
        }
}