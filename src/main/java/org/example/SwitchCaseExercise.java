package org.example;

public class SwitchCaseExercise {
    public static void main(String[] args) {
        String alatTulis = "Pensil" ;
        switch(alatTulis) {
            case "Pulpen": System.out.println(alatTulis + " Termasuk Alat Tulis");
            break;
            case "Pensil Warna": System.out.println(alatTulis + " Termasuk Alat Tulis");
            break;
            case "Spidol": System.out.println(alatTulis + " Termasuk Alat Tulis");
            break;
            case "Kapur": System.out.println(alatTulis + " Termasuk Alat Tulis");
            break;
            case "Krayon": System.out.println(alatTulis + " Termasuk Alat Tulis");
            break;
            case "Pensil": System.out.println(alatTulis + " Termasuk Alat Tulis");
            break;
            default : System.out.println(alatTulis + " Bukan Termasuk Alat Tulis");
        }
    }
}
