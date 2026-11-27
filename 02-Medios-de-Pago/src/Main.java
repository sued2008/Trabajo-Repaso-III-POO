ppublic class Main {
    public static void main(String[] args) {
        Tarjeta tarjeta = new Tarjeta("Juan", "1234");
        BilleteraVirtual billetera = new BilleteraVirtual("Pedro", "Mercado Pago");

        tarjeta.procesarPago(5000);
        billetera.procesarPago(2000);

        tarjeta.procesarPago(0);
        billetera.procesarPago(-500);
    }
}
