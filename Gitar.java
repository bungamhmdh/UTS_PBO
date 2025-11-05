public class Gitar extends AlatMusik {
    private int jumlahSenar;

    public Gitar(String nama, int jumlahSenar) {
        super(nama);
        this.jumlahSenar = jumlahSenar;
        this.jenisSuara = "petik/strumming";
    }

    @Override
    public void bunyi() {
        // override untuk menampilkan behavior khusus gitar
        System.out.println(nama + " (Gitar) dengan " + jumlahSenar + " senar berbunyi: " + jenisSuara);
    }

    public void petik() {
        System.out.println(nama + " sedang dipetik...");
    }
}
