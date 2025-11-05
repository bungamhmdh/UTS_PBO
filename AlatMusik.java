public class AlatMusik {
    protected String nama;
    protected String jenisSuara;

    public AlatMusik(String nama) {
        this.nama = nama;
        this.jenisSuara = "umum";
    }

    public void bunyi() {
        System.out.println(nama + " mengeluarkan bunyi: " + jenisSuara);
    }


    public void info() {
        System.out.println("Alat Musik: " + nama);
    }
}
