public class Direktur extends Manajer {
    private String visi;

    public Direktur(String nama, int id, String divisi, String visi) {
        super(nama, id, divisi);
        this.visi = visi;
    }

    public void tugasDirektur() {
        System.out.println(nama + " (Direktur) merumuskan visi: " + visi);
    }

    public void tampilkanSemua() {
        // memanggil semua method yang diwarisi / didefinisikan
        tugas();           // dari Pegawai
        tugasManajer();    // dari Manajer
        tugasDirektur();   // dari Direktur sendiri
    }
}
