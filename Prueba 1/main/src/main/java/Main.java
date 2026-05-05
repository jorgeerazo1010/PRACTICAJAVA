import modelo.CuentaCorriente;

public class Main {
    public static void main(String[] args) {

        CuentaCorriente cuenta = new CuentaCorriente(500, 300, false);

        System.out.println("----- INICIO -----");

        cuenta.mostrarSaldo();

        System.out.println("\nDepósito:");
        cuenta.depositar(200);
        cuenta.mostrarSaldo();

        System.out.println("\nRetiro:");
        cuenta.retirar(100);
        cuenta.mostrarSaldo();

        System.out.println("\nPrueba fallo:");
        cuenta.retirar(1000); // excede límite

        System.out.println("----- FIN -----");
    }
}

// PRACTICA JAVASCRIPT
