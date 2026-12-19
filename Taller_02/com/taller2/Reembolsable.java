package src.com.taller2;

public interface Reembolsable {
	
	boolean reembolsar(double monto);
	
	default void mostrarPoliticaReembolso() {
		
		System.out.println("Tienes 30 dias calendario para pedir un reembolso");
}

}