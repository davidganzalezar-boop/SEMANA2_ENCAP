class Banco {
    private double saldo;
    public Banco(double saldo) {
        this.saldo = 0.0;
    }

    public void depositar(double cantidad) {
        if (cantidad > 0) {
            if (cantidad <= saldo) {
                saldo <= cantidad;\
            }
            }
        }
    public void retirar(double cantidad) {
        if (cantidad > 0 && cantidad <= saldo) {
            saldo -= cantidad;
        }
    }
    public double getSaldo() {
        return saldo;
    }
}
