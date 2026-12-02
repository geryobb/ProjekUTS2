/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modul17;
import java.util.Scanner;//mengimpor objek scanner
public class Soal3 {//awal class Soal3
    public static void main(String[] args) {//awal program yang akan dijalankan
        
        //deklarasi variabel berikut:
        int x1, x2, x3, y1, y2, y3;
        double sisiA, sisiB, sisiC, keliling, luas;
        
        //meminta input dari pengguna menggunakan method bacatitik()
        x1 = bacaInput("X1: ");
        x2 = bacaInput("X2: ");
        x3 = bacaInput("X3: ");
        
        y1 = bacaInput("Y1: ");
        y2 = bacaInput("Y2: ");
        y3 = bacaInput("Y3: ");
        
        //menghitung jarak antara 2 titik menggunakan method hitungJarak()
        sisiA = hitungJarak(x1, x2, y1, y2);
        sisiB = hitungJarak(x1, x3, y1, y3);
        sisiC = hitungJarak(x2, x3, y2, y3);
        
        //menghitung dan menampilkan keliling segitiga menggunakan method hitungKeliling()
        keliling = hitungKeliling(sisiA, sisiB, sisiC);
        System.out.println("Keliling segitiga: "+keliling);
        
        //menghitung dan menampilkan luas segitiga menggunakan method hitungluas()
        luas = hitungLuas(sisiA, sisiB, sisiC, keliling);
        System.out.println("Luas segitiga: "+luas);
    }//akhir program yang dijalankan
    
    //method hitungJarak mengembalikan nilai bertipe double dan menerima parameter x1, x2, y1, y2
    static double hitungJarak(int x1, int x2, int y1, int y2){
        double selisihX = x2 - x1;//menghitung selisih 2 titik x
        double selisihY = y2 - y1;//menghitung selisih 2 titik y
        double jarak = Math.sqrt((selisihX*selisihX)+(selisihY*selisihY));//menghitung jarak menggunakan teorema pitagoras
        return jarak;//mengembalikan nilai dalam variabel jarak
    }
    
    //method hitungKeliling mengembalikan nilai bertipe double dan menerima parameter sisiA, sisiB, sisiC
    static double hitungKeliling(double sisiA, double sisiB, double sisiC){
        double keliling = sisiA + sisiB + sisiC;//menghitung keliling segitiga
        return keliling;//mengembalikan nilai dalam variabel keliling
    }
    
    //using heron's formula
    //method hitungLuas mengembalikan nilaibertipe double dan menerima parameter sisiA, sisiB, sisiC, keliling
    static double hitungLuas(double sisiA, double sisiB, double sisiC, double keliling){
        double s = keliling/2;//menghitung s (semiperimeter) 
        double luas = Math.sqrt(s*(s-sisiA)*(s-sisiB)*(s-sisiC));//menghitung luas segitiga menggunakan rumus heron
        return luas;//mengembalikan nilai dalam variabel luas
    }
    
    //method bacaInput mengembalikan nilai bertipe int dan menerima parameter word
    static int bacaInput(String word){
        Scanner dante = new Scanner(System.in);//mengimplementasi scanner untuk menerima input pengguna
        int input;//deklarasi variabel input bertipe int
        //meminta nilai untuk mengisi variabel input
        System.out.print(word);
        input = dante.nextInt();
        return input;//mengembalikan nilai dalam variabel input
    }
    
}//akhir class Soal3
