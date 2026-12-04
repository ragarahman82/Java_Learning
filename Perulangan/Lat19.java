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

    @Override
    public String toString() {
        return "Nama: " + nama +
               ", Umur: " + umur +
               ", Jurusan: " + jurusan;
    }
}

public class Lat19 {
    public static void main(String[] args) {
        Mahasiswa[] daftar = {
            new Mahasiswa("Raga", 20, "TI"),
            new Mahasiswa("Ahmad", 21, "SI"),
            new Mahasiswa("Budi", 19, "TI"),
            new Mahasiswa("Ali", 20, "PAI"),
            new Mahasiswa("Hasan", 22, "TI")
        };

        for (Mahasiswa mahasiswa : daftar) {
            System.out.println(mahasiswa);
        }
    }
}