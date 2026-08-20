public class Main {

    public static void main(String[] args) {

        Conta conta = new Conta(
                "Neweverton da Silva",
                "4100-5",
                6920.10
        );


        // ESTADO 1
        System.out.println("\n===== ESTADO 1 — CONTA CRIADA =====");

        conta.consultarSaldo();


        // ESTADO 2
        System.out.println("\n===== ESTADO 2 — APÓS DEPÓSITO =====");

        conta.depositar(74920.00);

        conta.consultarSaldo();


        // ESTADO 3
        System.out.println("\n===== ESTADO 3 — APÓS SAQUE =====");

        conta.sacar(300.00);

        conta.consultarSaldo();


        // ESTADO 4
        System.out.println("\n===== ESTADO 4 — APÓS BLOQUEIO =====");

        conta.bloquearConta();

        conta.consultarSaldo();


        // TESTE DE DEPÓSITO COM CONTA BLOQUEADA
        System.out.println("\n===== TESTE — DEPÓSITO COM CONTA BLOQUEADA =====");

        conta.depositar(500.00);


        // ESTADO 5
        System.out.println("\n===== ESTADO 5 — APÓS ENCERRAMENTO =====");

        conta.encerrarConta();

        conta.consultarSaldo();
    }
}