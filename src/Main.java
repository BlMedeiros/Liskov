//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        FreteGratis freteGratis = new FreteGratis();
        ProcessadorDePagamento pagamento = new ProcessadorDePagamento();


        Pedido pedido = new Pedido(1200);

        pagamento.processar(pedido, freteGratis);

    }
}