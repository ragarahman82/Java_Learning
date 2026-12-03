package Perulangan;

import java.util.Scanner;

public class Lat17 {

    double panjang;
    double lebar;

    double hitungLuas() {
        return panjang * lebar;
    }

    double hitungKeliling() {
        return 2 * (panjang + lebar);
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        PersegiPanjang pp = new PersegiPanjang();

        System.out.print("Masukkan panjang: ");
        pp.panjang = input.nextDouble();

        System.out.print("Masukkan lebar: ");
        pp.lebar = input.nextDouble();

        System.out.println("Luas: " + pp.hitungLuas());
        System.out.println("Keliling: " + pp.hitungKeliling());

        input.close();
    }
}
