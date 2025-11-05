public class Manajer extends Pegawai {
    protected String divisi;

    public Manajer(String nama, int id, String divisi) {
        super(nama, id);
        this.divisi = divisi;
    }

    public void tugasManajer() {
        System.out.println(nama + " (Manajer " + divisi + ") mengatur tim dan membuat laporan.");
    }

    
}
