public class Conta {

    String titular;     
    private double saldo; 

    
    public double getSaldo() {
        return saldo;
    }

    public void setSaldo(double saldo) {
        if (saldo >= 0) {
            this.saldo = saldo;
        } else {
            System.out.println("Não pode saldo negativo!");
        }
    }
}