public class BilleteraVirtual extends MedioPago {
    private String nombreAplicacion;

    public BilleteraVirtual(String titular, String nombreAplicacion) {
        super(titular);
        this.nombreAplicacion = nombreAplicacion;
    }

    @Override
    public void procesarPago(double monto) {
        if (esMontoValido(monto)) {
            System.out.println("Titular: " + getTitular());
            System.out.println("Aplicacion: " + nombreAplicacion);
            System.out.println("Pago de $" + monto);
        }
    }
}
