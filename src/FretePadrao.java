public class FretePadrao implements EstrategiaDeFrete{

    @Override
    public double calcularValorFinal(Pedido pedido) {

        double valorFrete = 20.0;

        return pedido.getValorBruto() + valorFrete;
    }
}
