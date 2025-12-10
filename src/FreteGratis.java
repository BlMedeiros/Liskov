public class FreteGratis implements EstrategiaDeFrete{

    double valorFrete;

    @Override
    public double calcularValorFinal(Pedido pedido) {

        return pedido.getValorBruto();
    }
}
