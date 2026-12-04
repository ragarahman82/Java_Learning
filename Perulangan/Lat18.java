package Perulangan;

public class Lat18 {
    private double saldo;

    public Lat18(String nama, double saldo) {
        this.saldo = saldo;
    }

    void setor(double jumlah) {
        if (jumlah > 0) {
            saldo += jumlah;
            System.out.println("Setor berhasil.");
        } else {
            System.out.println("Jumlah setor harus lebih dari 0.");
        }
    }

    void tarik(double jumlah) {
        if (jumlah <= 0) {
            System.out.println("Jumlah penarikan tidak valid.");
        } else if (jumlah > saldo) {
            System.out.println("Saldo tidak mencukupi.");
        } else {
            saldo -= jumlah;
            System.out.println("Penarikan berhasil.");
        }
    }

    double getSaldo() {
        return saldo;
    }

    public static void main(String[] args) {
        Lat18 akun = new Lat18("Raga", 100000);

        akun.setor(50000);
        akun.tarik(30000);

        System.out.println("Saldo akhir: " + akun.getSaldo());
    }
}

