public class Conta {

	// Atributos
	private String titular;
	private String numero;
	private double saldo;
	private double limite;
	private String status;

	// Construtor
	public Conta(String titular, String numero, double limite) {
		this.titular = titular;
		this.numero = numero;
		this.saldo = 0.0;
		this.limite = limite;
		this.status = "ATIVA";
	}

	// Métodos
	public void depositar(double valor) {

	    if (!status.equals("ATIVA")) {
	        System.out.println("Operação não permitida. A conta não está ativa.");
	        return;
	    }

	    if (valor > 0) {
	        saldo += valor;
	        System.out.printf("Depósito realizado: R$ %.2f%n", valor);

	    } else {
	        System.out.println("O valor do depósito deve ser maior que zero.");
	        return;
	    }
	}

	public void sacar(double valor) {
		
		if (!status.equals("ATIVA")) {
			System.out.println("Operação não permitida. A conta não está ativa.");
			return;
		}

		if (valor <= 0) {
			System.out.println("O valor do saque deve ser maior que zero.");
			return;
		}

		if (valor <= saldo) {
			saldo -= valor;

			System.out.printf("Saque realizado: R$ %.2f%n", valor);
		} else 
		{
			System.out.println("Saldo insuficiente.");
		}
	}

	public void bloquearConta() {
		status = "BLOQUEADA";

		System.out.println("Conta bloqueada pelo sistema!");
	}

	public void encerrarConta() {
		status = "ENCERRADA";

		System.out.println("Conta encerrada pelo titular.");
	}

	public void consultarSaldo() {
		System.out.println("Titular " + titular);
		System.out.printf("Saldo:  R$ %.2f%n", saldo);
		System.out.println("Status: " + status);
	}

}
