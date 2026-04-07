package modelo;

public class CuentaCorriente {

    private double saldo;
    private double limiteSobregiro;
    private boolean activa;

    // Constructor
    public CuentaCorriente(double saldo, double limiteSobregiro, boolean activa){
        this.saldo = saldo;
        this.limiteSobregiro = limiteSobregiro;
        this.activa = activa;
    }

    // Métodos
    public void depositar(double monto) {
        if(monto <= 0){
            System.out.println("Fallo: monto inválido");
        } else {
            saldo += monto;
            System.out.println("Depósito exitoso");
        }
    }

    public void retirar(double monto) {
        if(!activa){
            System.out.println("Fallo: cuenta inactiva");
        } else if(monto <= 0){
            System.out.println("Fallo: monto inválido");
        } else if(saldo - monto < -limiteSobregiro){
            System.out.println("Fallo: excede el límite de sobregiro");
        } else {
            saldo -= monto;
            System.out.println("Retiro exitoso");
        }
    }

    public void mostrarSaldo() {

        if(!activa){
            System.out.println("Fallo: cuenta inactiva");}
        else{
            System.out.println("Su saldo es de: " + saldo);
    }
    }
}
