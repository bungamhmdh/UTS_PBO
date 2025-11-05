public class Pegawai {
    protected String nama;
    protected int id;

    public Pegawai(String nama, int id) {
        this.nama = nama;
        this.id = id;
    }

    public void tugas() {
        System.out.println(nama + " (ID: " + id + ") menjalankan tugas pegawai umum.");
    }
}
