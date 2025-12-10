public class Pedido {

    protected double valorBruto;
    protected double valorFinal;
    protected EstrategiaDeFrete frete;

    public Pedido(double valorBruto) {
        this.valorBruto = valorBruto;
        this.valorFinal = valorBruto;
    }

    // Getters
    public double getValorFinal() { return valorFinal; }
    // .


    public double getValorBruto() {
        return valorBruto;
    }

    public void setValorBruto(double valorBruto) {
        this.valorBruto = valorBruto;
    }

    public void setValorFinal(double valorFinal) {
        this.valorFinal = valorFinal;
    }

    public void setValorFrete(EstrategiaDeFrete valorFrete) {
        this.frete = valorFrete;
    }
}

