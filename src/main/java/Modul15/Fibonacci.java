/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modul15;
//Soal 3
//mulai 
//	deklarasi bilanganN, bilanganN+1, bilanganN+2
//	for(int i = 0; i<=20; i++)
//		bilanganN+2 = bilanganN+bilanganN+2
//		bilangan
//	
//	tampilkan max
//	tampilkan min
//	tampilkan average
//	tampilkan rentang
//	tampilkan varians
//	tampilkan deviasi standar
//akhir

public class Fibonacci {//awal class Fibonacci
    public static void main(String[] args) {//awal program yang akan dijalankan
        int n = 1, n2 = 1, n3;//deklarasi variabel n, n2, n3 sebagai integer
        System.out.print("Fibonacci: ");//menampilkan string Fibonacci: 
        for(int i = 0; i<=20; i++){//perulangan selama i<=20
            System.out.print(n+" ");//menampilkan nilai n
            n3 = n+n2;//menghitung nilai selanjutnya atau suku ke 3
            n = n2;//menyimpan nilai n2 ke n 
            n2 = n3;//menyimpan nilai n3 ke n2
        }//akhir perulangan
    }//akhir program yang dijalankan
}//akhir class Fibonacci
