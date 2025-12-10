public class ProcessadorDePagamento {
    public void processar(Pedido pedido, EstrategiaDeFrete frete) {
        pedido.setValorFinal(frete.calcularValorFinal(pedido));

        if (pedido.getValorFinal() < pedido.valorBruto) {
            throw new IllegalStateException("Erro de contrato: O valor final não pode ser menor que o valor bruto após a aplicação do frete.");
        }
    }
}