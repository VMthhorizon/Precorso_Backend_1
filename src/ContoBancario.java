public class ContoBancario {

    public int idConto;
    public double saldo;

    public ContoBancario() {
        this.idConto = (int) Math.floor((Math.random() * 10000));
        this.saldo = 0;
    }

    public double deposit(double addMoney) {
        return this.saldo += addMoney;
    }

    public double withdraw(double subtractMoney) {
        if (subtractMoney > this.saldo) {
            return this.saldo -= subtractMoney;
        } else {
            System.out.println("SALDO INSUFFICIENTE");
            return this.saldo;
        }
    }

    public void printDetails() {
        System.out.println("Id Conto: " + this.idConto);
        System.out.println("Saldo: " + this.saldo);
    }
}
