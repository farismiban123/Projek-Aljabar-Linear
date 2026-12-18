/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package entity;

/**
 *
 * @author Faris M Rabbani
 */
public class GaussJordan {
    private double[][] matriksAwal;
    private String[] langkah;
    private int jumlahLangkah = 0;

    public GaussJordan(){
        this.langkah = new String[20];
    }

    public String tampilkanMatriks() {
        StringBuilder hasil = new StringBuilder();

        for (int i = 0; i < matriksAwal.length; i++) {
            for (int j = 0; j < matriksAwal[i].length; j++) {
                hasil.append(String.format("%10.3f", matriksAwal[i][j]));
            }
            hasil.append("\n");
        }

        hasil.append("\n");

        return hasil.toString();
    }

    private void masukanLangkah(String langkahBaru){
        langkah[jumlahLangkah] = langkahBaru;
        jumlahLangkah++;
    }

    public void tukarBaris(int baris1, int baris2) {
        double[] temp = matriksAwal[baris1];
        matriksAwal[baris1] = matriksAwal[baris2];
        matriksAwal[baris2] = temp;

        masukanLangkah("OBE: R" + (baris1 + 1) + " <-> R" + (baris2 + 1));

        //System.out.println("OBE: R" + (baris1 + 1) + " <-> R" + (baris2 + 1));
        tampilkanMatriks();
    }

    public void kaliBaris(int baris, double faktor) {
        for (int j = 0; j < matriksAwal[baris].length; j++) {
            matriksAwal[baris][j] *= faktor;
        }

        masukanLangkah("OBE: R" + (baris + 1) + " -> " + faktor + "R" + (baris + 1));

        //System.out.println("OBE: R" + (baris + 1) + " -> " + faktor + "R" + (baris + 1));
        tampilkanMatriks();
    }

    public void tambahBaris(int barisTujuan, int barisSumber, double faktor) {
        for (int j = 0; j < matriksAwal[barisTujuan].length; j++) {
            matriksAwal[barisTujuan][j] += faktor * matriksAwal[barisSumber][j];
        }

        masukanLangkah("OBE: R" + (barisTujuan + 1) + " -> R" + (barisTujuan + 1) + " + (" + faktor + ")R" + (barisSumber + 1));
        //System.out.println("OBE: R" + (barisTujuan + 1) + " -> R" + (barisTujuan + 1) + " + (" + faktor + ")R" + (barisSumber + 1));
    }

    public void ubahKeRREF() {
        jumlahLangkah = 0;
        int jumlahBaris = matriksAwal.length;
        int jumlahKolom = matriksAwal[0].length;

        int barisPivot = 0;

        for (int kolom = 0; kolom < jumlahKolom && barisPivot < jumlahBaris; kolom++) {

            // Mencari baris yang memiliki pivot bukan nol
            int barisTerpilih = barisPivot;

            while (barisTerpilih < jumlahBaris && Math.abs(matriksAwal[barisTerpilih][kolom]) < 1e-10) {
                barisTerpilih++;
            }

            // Jika tidak ditemukan pivot, lanjut ke kolom berikutnya
            if (barisTerpilih == jumlahBaris) {
                continue;
            }

            // Menukar baris jika posisi pivot berbeda
            if (barisTerpilih != barisPivot) {
                tukarBaris(barisPivot, barisTerpilih);
            }

            // Membuat nilai pivot menjadi 1
            double pivot = matriksAwal[barisPivot][kolom];

            if (Math.abs(pivot - 1) > 1e-10) {
                kaliBaris(barisPivot, 1.0 / pivot);
            }

            // Mengubah seluruh elemen lain dalam kolom pivot menjadi 0
            for (int i = 0; i < jumlahBaris; i++) {

                if (i != barisPivot) {

                    double faktor = -matriksAwal[i][kolom];

                    if (Math.abs(faktor) > 1e-10) {
                        tambahBaris(i, barisPivot, faktor);
                    }
                }
            }

            barisPivot++;
        }

        System.out.println("Matriks Eselon Baris Tereduksi (RREF):");
        tampilkanMatriks();
    }

    public double[][] getMatriksAwal() {
        return matriksAwal;
    }

    public void setMatriksAwal(double[][] matriksAwal) {
        this.matriksAwal = matriksAwal;
    }

    public String[] getLangkah() {
        return langkah;
    }

    public void setLangkah(String[] langkah) {
        this.langkah = langkah;
    }
}
