package Perulangan;

class Mahasiswa {
    String nama;
    int umur;
    String jurusan;

    Mahasiswa(String nama, int umur, String jurusan) {
        this.nama = nama;
        this.umur = umur;
        this.jurusan = jurusan;
    }

    void perkenalan() {
        System.out.println("Nama: " + nama);
        System.out.println("Umur: " + umur);
        System.out.println("Jurusan: " + jurusan);
        System.out.println("------------------");
    }
    public static void main(String[] args) {

        Mahasiswa m1 = new Mahasiswa("Raga", 20, "Teknik Informatika");
        Mahasiswa m2 = new Mahasiswa("Ahmad", 21, "Sistem Informasi");
        Mahasiswa m3 = new Mahasiswa("Budi", 19, "Teknik Informatika");

        m1.perkenalan();
        m2.perkenalan();
        m3.perkenalan();
    }
}