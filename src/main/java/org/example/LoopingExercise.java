package org.example;

public class LoopingExercise {
    public static void main(String[] args){
//        for (int i = 2; i <= 100; i+=2) { //melakukan pengulangan angka dari 2 hingga 100 dengan penambahan 2
//            System.out.println("number:" + i);

        int i = 3;
        boolean kondisi = true; //digunakan untuk menyimpan nilai logika
        System.out.println("Berikut bilangan pertambahan 3 dimulai dari 0 hingga 99");
        while (kondisi) {
            System.out.println("Angka Berikutnya Adalah " +  i);
        if (i == 99) {
            kondisi = false;
            }
            i+=3;
        }
        System.out.println("Bilangan Berakhir");
    }
}

