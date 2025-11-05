public class AkunBank {
    private String nomorRekening;      // tidak bisa diakses langsung oleh subclass
    protected double saldoProtected;   // bisa diakses oleh subclass
    public String namaPemilik;         // bisa diakses publik

    public AkunBank(String nomor, String pemilik, double saldoAwal) {
        this.nomorRekening = nomor;
        this.namaPemilik = pemilik;
        this.saldoProtected = saldoAwal;
    }

    // getter untuk nomorRekening (private)
    public String getNomorRekening() {
        return nomorRekening;
    }

    // method publik untuk deposit
    public void deposit(double jumlah) {
        saldoProtected += jumlah;
        System.out.println("Deposit: " + jumlah + ", Saldo sekarang: " + saldoProtected);
    }
}
