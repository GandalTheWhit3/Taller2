package src.com.taller2;

public class TransferenciaBancaria extends MetodoPago {
	private static final double COMISION_FIJA = 1.50;

		public TransferenciaBancaria(String titular, double saldo) {
			super(titular, saldo);
}

	@Override
	public boolean procesarPago(double monto) {
		if (montoValido(monto) == false) {
			System.out.println("Ingresa un monto valido mayor que cero para transferir");
				return false;
    }

    double costoTotal = monto + COMISION_FIJA;
    	if (saldoDisponible < costoTotal) {
    		System.out.println("Saldo insuficiente... necesitas " + costoTotal + " USD con la comision incluida");
    			return false;
    }

    saldoDisponible = saldoDisponible - costoTotal;
    	System.out.println(idAuditoria + " - Se transfirieron " + monto + " USD. Comision: " + COMISION_FIJA + " USD. Total descontado: " + costoTotal + " USD. Tu saldo es de " + saldoDisponible + " USD");
    		return true;
}

}