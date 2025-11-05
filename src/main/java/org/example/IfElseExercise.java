package org.example;

public class IfElseExercise {
    public static void main(String[] args) {
        int pembelian = 100000;
        System.out.println("Pembelian Anda Rp " +pembelian);
        if(pembelian >= 200000) {
            System.out.println("Kamu Mendapatkan Diskon Sebesar 10%");
        } else if(pembelian >= 50000) {
            System.out.println("Kamu Mendapatkan Diskon Sebesar 5%");
        } else {
            System.out.println("Kamu Kurang Dari Minimum Belanja Untuk Mendapatkan Diskon");
        }
    }
}
