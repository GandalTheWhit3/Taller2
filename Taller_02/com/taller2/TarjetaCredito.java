package src.com.taller2;

public class TarjetaCredito extends MetodoPago implements Reembolsable {
	private double limiteCredito;

	public TarjetaCredito(String titular, double saldo, double limite) {
		super(titular, saldo);
		this.limiteCredito = limite;
}

		@Override
		public boolean procesarPago(double monto) {
			if (montoValido(monto) == false) {
				System.out.println("Ingresa un monto valido mayor que cero para pagar con tarjeta");
				return false;
    }

    if (monto > saldoDisponible + limiteCredito) {
    	System.out.println("El saldo y el credito disponible no alcanzan para este pago...");
        return false;
    }

    saldoDisponible = saldoDisponible - monto;
    System.out.println(idAuditoria + " Se aprobó el pago con tarjeta por " + monto + " USDy  tu saldo es de " + saldoDisponible + " USD");
    return true;
}

	@Override
	public boolean reembolsar(double monto) {
		if (montoValido(monto)) {
        saldoDisponible = saldoDisponible + monto;
        System.out.println("Se devolvieron " + monto + " USD a " + titular);

        System.out.println(idAuditoria + " Saldo después del reembolso: "
                + saldoDisponible + " USD");
        return true;
    }
    System.out.println("Monto de reembolso invalido");
    return false;
}

	@Override
	public Reembolsable obtenerReembolsable() {
		return this;
}

	public double getLimiteCredito() {
		return limiteCredito;
}

}