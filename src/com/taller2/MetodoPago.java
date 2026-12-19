package src.com.taller2;

public abstract class MetodoPago {
	protected String titular;
	protected double saldoDisponible;
	protected final String idAuditoria;
	public static int totalMetodosCreados;

	static {
		totalMetodosCreados = 0;
		System.out.println("[AUDITORIA SISTEMA] Modulo de Metodos de Pago inicializado formalmente");
}

{
    	String numero = "" + (totalMetodosCreados + 1);
    	String codigo = "AUD-A";
    	int cantidadCeros = 7 - numero.length();

    for (int i = 0; i < cantidadCeros; i++) {
        codigo = codigo + "0";
    }

    idAuditoria = codigo + numero;
    totalMetodosCreados++;
    System.out.println("Se registro el metodo de pago numero "
            + totalMetodosCreados + " con el codigo " + idAuditoria + ".");
}

	public MetodoPago(String titular, double saldo) {
		this.titular = titular;
		this.saldoDisponible = saldo;
}

	protected boolean montoValido(double monto) {
		if (monto > 0) {
			if (monto <= Double.MAX_VALUE) {
				return true;
        }
    }
    return false;
}

	public abstract boolean procesarPago(double monto);

	public boolean procesarPago(double monto, String moneda) {
		double tasa = 1.0;
		if ("EUR".equals(moneda)) {
        tasa = 1.10;
    } else if ("MXN".equals(moneda)) {
        tasa = 0.055;
    }

    double montoUSD = monto * tasa;
    System.out.println(monto + " " + moneda + " equivalen a "
            + montoUSD + " USD y la tasa aplicada: " + tasa);
    return procesarPago(montoUSD);
}

	public String getTitular() {
    return titular;
}

	public double getSaldoDisponible() {
    return saldoDisponible;
}

	public Reembolsable obtenerReembolsable() {
    return null;
}

}