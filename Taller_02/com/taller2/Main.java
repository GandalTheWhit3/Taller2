package src.com.taller2;


public class Main {
	public static void main(String[] args) {
	MetodoPago[] metodos = new MetodoPago[2];
	metodos[0] = new TarjetaCredito("Ana", 100, 200);
	metodos[1] = new TransferenciaBancaria("Luis", 250);

System.out.println("Metodos de pago registrados: "  + MetodoPago.totalMetodosCreados);

    for (int i = 0; i < metodos.length; i++) {
    	System.out.println(metodos[i].getTitular()+ " tiene un saldo inicial de " + metodos[i].getSaldoDisponible() + " USD");
        metodos[i].procesarPago(150);
    }

    metodos[0].procesarPago(20, "EUR");

    for (int i = 0; i < metodos.length; i++) {
        Reembolsable servicio = metodos[i].obtenerReembolsable();
        if (servicio == null) {
        	System.out.println("El metodo de pago de "  + metodos[i].getTitular() + " no permite reembolsos...");
        } else {
            servicio.mostrarPoliticaReembolso();
            servicio.reembolsar(30);
        }
    }
}

}

