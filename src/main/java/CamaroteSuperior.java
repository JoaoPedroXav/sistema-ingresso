public class CamaroteSuperior extends VIP {
    private double valorAdicional;

    public CamaroteSuperior(double valor, double valorVIP, double valorAdicional) {
        super(valor, valorVIP);
        this.valorAdicional = valorAdicional;
    }

    public double getValorIngresso() {
        return getValorVIP() + valorAdicional;
    }
}
