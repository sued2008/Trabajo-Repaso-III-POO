public class Tarjeta extends MedioPago {
    private String ultimosCuatroDigitos;

    public Tarjeta(String titular, String ultimosCuatroDigitos) {
        super(titular);
        this.ultimosCuatroDigitos = ultimosCuatroDigitos;
    }

    @Override
    public void procesarPago(double monto) {
        if (esMontoValido(monto)) {
            System.out.println("Titular: " + getTitular());
            System.out.println("Tarjeta: " + ultimosCuatroDigitos);
            System.out.println("Pago de $" + monto);
        }
    }
}
