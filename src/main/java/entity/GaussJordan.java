/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package entity;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Faris M Rabbani
 */
public class GaussJordan {
    private double[][] matriksAsli;
    private double[][] matriksAwal;
    private String[] langkah;
    private int jumlahLangkah = 0;
    private static final double EPSILON = 1e-10;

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
    }

    public void kaliBaris(int baris, double faktor) {
        for (int j = 0; j < matriksAwal[baris].length; j++) {
            matriksAwal[baris][j] *= faktor;
        }

        masukanLangkah("OBE: R" + (baris + 1) + " -> " + faktor + "R" + (baris + 1));
    }

    public void tambahBaris(int barisTujuan, int barisSumber, double faktor) {
        for (int j = 0; j < matriksAwal[barisTujuan].length; j++) {
            matriksAwal[barisTujuan][j] += faktor * matriksAwal[barisSumber][j];
        }

        masukanLangkah("OBE: R" + (barisTujuan + 1) + " -> R" + (barisTujuan + 1) + " + (" + faktor + ")R" + (barisSumber + 1));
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

        if (matriksAwal == null) {
            throw new IllegalArgumentException("Matriks tidak boleh null.");
        }

        this.matriksAwal = new double[matriksAwal.length][];
        this.matriksAsli = new double[matriksAwal.length][];

        for (int i = 0; i < matriksAwal.length; i++) {

            if (matriksAwal[i] == null) {
                throw new IllegalArgumentException("Baris tidak boleh null.");
            }

            this.matriksAwal[i] = matriksAwal[i].clone();
            this.matriksAsli[i] = matriksAwal[i].clone();
        }
    }

    private List<Integer> cariKolomPivot() {

        List<Integer> kolomPivot = new ArrayList<>();

        for (int i = 0; i < matriksAwal.length; i++) {

            for (int j = 0; j < matriksAwal[i].length; j++) {

                if (Math.abs(matriksAwal[i][j]) > EPSILON) {
                    kolomPivot.add(j);
                    break;
                }
            }
        }

        return kolomPivot;
    }

    public String tampilkanBasisKolom() {

        StringBuilder hasil = new StringBuilder();

        List<Integer> pivot = cariKolomPivot();

        hasil.append("BASIS KOLOM:\n");

        if (pivot.isEmpty()) {
            hasil.append("Basis kolom kosong.\n");
            return hasil.toString();
        }

        for (int kolom : pivot) {

            hasil.append("Kolom ").append(kolom + 1).append(":\n");

            for (int i = 0; i < matriksAsli.length; i++) {

                hasil.append(
                    String.format("%10.3f\n", matriksAsli[i][kolom])
                );
            }

            hasil.append("\n");
        }

        hasil.append("Dimensi ruang kolom: ").append(pivot.size());

        return hasil.toString();
    }

    public String tampilkanBasisBaris() {

        StringBuilder hasil = new StringBuilder();

        hasil.append("BASIS BARIS:\n");

        int jumlahBasis = 0;

        for (int i = 0; i < matriksAwal.length; i++) {

            boolean barisTidakNol = false;

            for (int j = 0; j < matriksAwal[i].length; j++) {

                if (Math.abs(matriksAwal[i][j]) > EPSILON) {
                    barisTidakNol = true;
                    break;
                }
            }

            if (barisTidakNol) {

                jumlahBasis++;

                hasil.append("Baris ").append(i + 1).append(":\n");

                for (int j = 0; j < matriksAwal[i].length; j++) {

                    hasil.append(
                        String.format("%10.3f", matriksAwal[i][j])
                    );
                }

                hasil.append("\n");
            }
        }

        hasil.append("\nDimensi ruang baris: ").append(jumlahBasis);

        return hasil.toString();
    }

    public String tampilkanBasisRuangKosong() {

        StringBuilder hasil = new StringBuilder();

        int jumlahKolom = matriksAwal[0].length;

        List<Integer> pivot = cariKolomPivot();

        hasil.append("BASIS RUANG KOSONG (NULL SPACE):\n");

        // Mencari kolom yang tidak memiliki pivot
        List<Integer> kolomBebas = new ArrayList<>();

        for (int j = 0; j < jumlahKolom; j++) {

            if (!pivot.contains(j)) {
                kolomBebas.add(j);
            }
        }

        // Jika tidak ada variabel bebas
        if (kolomBebas.isEmpty()) {

            hasil.append("Tidak memiliki basis nonzero.\n");
            hasil.append("Null Space = {0}\n");
            hasil.append("Dimensi ruang kosong: 0");

            return hasil.toString();
        }

        int nomorBasis = 1;

        // Membuat vektor basis untuk setiap variabel bebas
        for (int kolomBebasSaatIni : kolomBebas) {

            double[] vektor = new double[jumlahKolom];

            // Variabel bebas bernilai 1
            vektor[kolomBebasSaatIni] = 1;

            // Menghitung nilai variabel pivot
            for (int i = 0; i < pivot.size(); i++) {

                int kolomPivot = pivot.get(i);

                vektor[kolomPivot] =
                    -matriksAwal[i][kolomBebasSaatIni];
            }

            hasil.append("Vektor Basis ").append(nomorBasis).append(":\n");

            for (int i = 0; i < jumlahKolom; i++) {

                double nilai = vektor[i];

                if (Math.abs(nilai) < EPSILON) {
                    nilai = 0;
                }

                hasil.append(String.format("%10.3f\n", nilai));
            }

            hasil.append("\n");

            nomorBasis++;
        }

        hasil.append("Dimensi ruang kosong: ").append(kolomBebas.size());

        return hasil.toString();
    }
    
    public String tampilkanRankNullity() {

        StringBuilder hasil = new StringBuilder();

        // Mengambil jumlah kolom pivot
        List<Integer> pivot = cariKolomPivot();

        int rank = pivot.size();

        // Menghitung jumlah kolom
        int jumlahKolom = matriksAwal[0].length;

        // Menghitung nullity
        int nullity = jumlahKolom - rank;

        hasil.append("TEOREMA RANK-NULLITY\n\n");

        hasil.append("Jumlah kolom matriks : ")
            .append(jumlahKolom).append("\n");

        hasil.append("Rank                 : ")
            .append(rank).append("\n");

        hasil.append("Nullity              : ")
            .append(nullity).append("\n\n");

        hasil.append("Verifikasi:\n");

        hasil.append("Rank + Nullity = Jumlah Kolom\n");

        hasil.append(rank)
            .append(" + ")
            .append(nullity)
            .append(" = ")
            .append(jumlahKolom)
            .append("\n\n");

        if (rank + nullity == jumlahKolom) {
            hasil.append("Teorema Rank-Nullity TERPENUHI.");
        } else {
            hasil.append("Teorema Rank-Nullity TIDAK TERPENUHI.");
        }

        return hasil.toString();
    }

    public String[] getLangkah() {
        return langkah;
    }

    public void setLangkah(String[] langkah) {
        this.langkah = langkah;
    }
}
