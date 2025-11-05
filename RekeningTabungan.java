public class RekeningTabungan extends AkunBank {
    private double bunga; // persen misal 1.5 = 1.5%

    public RekeningTabungan(String nomor, String pemilik, double saldoAwal, double bunga) {
        super(nomor, pemilik, saldoAwal);
        this.bunga = bunga;
    }

    public void applyBunga() {
        // akses saldoProtected (protected) langsung
        double tambahan = saldoProtected * (bunga / 100.0);
        saldoProtected += tambahan;
        System.out.println("Bunga " + bunga + "% diterapkan: +" + tambahan + ", Saldo: " + saldoProtected);
    }

    public void infoRekening() {
        // nomorRekening private -> harus lewat getter
        System.out.println("Rekening: " + getNomorRekening() + ", Pemilik: " + namaPemilik + ", Saldo: " + saldoProtected);
    }
}
