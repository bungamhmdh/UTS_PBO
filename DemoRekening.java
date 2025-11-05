public class DemoRekening {
    public static void main(String[] args) {
        RekeningTabungan r = new RekeningTabungan("123-456", "Andi", 1000000.0, 1.5);
        r.infoRekening();    // mengakses nomor lewat getter
        r.deposit(500000);   // method inherited
        r.applyBunga();      // akses protected saldo
    }
}
