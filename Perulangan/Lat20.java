package Perulangan;

public class Lat20 {
    static class Mahasiswa {
        String nama;
        int umur;
        String jurusan;
        static int jumlah = 0;

        Mahasiswa(String nama, int umur, String jurusan) {
            this.nama = nama;
            this.umur = umur;
            this.jurusan = jurusan;
            jumlah++;
        }

        void perkenalan() {
            System.out.println("Nama: " + nama);
            System.out.println("Jurusan: " + jurusan);
        }
    }

    public static void main(String[] args) {
        Mahasiswa m1 = new Mahasiswa("Raga", 20, "TI");
        Mahasiswa m2 = new Mahasiswa("Ahmad", 21, "SI");
        Mahasiswa m3 = new Mahasiswa("Budi", 19, "TI");

        m1.perkenalan();
        m2.perkenalan();
        m3.perkenalan();
        System.out.println("Jumlah mahasiswa: " + Mahasiswa.jumlah);
    }
}

