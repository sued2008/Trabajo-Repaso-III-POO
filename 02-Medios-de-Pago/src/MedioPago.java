public class MedioPago {
    private String titular;

    public MedioPago(String titular) {
        this.titular = titular;
    }

    public String getTitular() {
        return titular;
    }

    protected boolean esMontoValido(double monto) {
        if (monto > 0 && Double.isFinite(monto)) {
            return true;
        }

        System.out.println("Monto invalido");
        return false;
    }

    public void procesarPago(double monto) {
        if (esMontoValido(monto)) {
            System.out.println("Pago de $" + monto);
        }
    }
}
