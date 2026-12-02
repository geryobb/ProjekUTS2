/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modul18;
public class Soal5 {//awal class Soal5
    public static void main(String[] args) {//awal program yang akan dijalankan
        //deklarasi dan inisialisasi array dan variabel berikut
        int[] Bil ={ 23, 26, 30, 32, 33, 69, 50, 70, 80, 55, 76, 53, 21};
        int[] ganjil;
        int[] genap;
        int panjangGanjil = 0;
        int panjangGenap = 0;
        int a = 0, b = 0, c = 0;
        
        //menemtukan panjang array ganjil dan genap
        for (int i = 0; i < Bil.length; i++) {//melakukan perulangan sebanyak panjang array Bil
            if (Bil[i] % 2 == 0){//apakah elemen ke-i pada array Bil habis bagi 2
                panjangGenap++;//jika benar panjangGenap +1
            } else {//jika salah
                panjangGanjil++;//panjangGanjil +1
            }
        }
        
        //mendeklarasi panjang array ganjil dan genap sebanyak panjangGanjil dan panjangGenap
        ganjil = new int[panjangGanjil];
        genap = new int[panjangGenap];
        
        while ((a+b) != Bil.length){//melakukan perulangan selama (a+b) tidak sama dengan panjang array Bil
            if (Bil[c] % 2 == 0){//apakah elemen ke-c pada array Bil habis bagi 2
                genap[a] = Bil[c];//jika benar, menyimpan elemen ke-c pada array Bil ke elemen ke-a [ada array genap
                a++;//a + 1
                c++;//c + 1
            } else {//jika salah
                ganjil[b] = Bil[c];//menyimpan elemen ke-c pada array Bil ke elemen ke-b [ada array ganjil
                b++;//b + 1
                c++;//c + 1
            }
        }
        
        //menampilkan array ganjil
        System.out.println("Ganjil: ");
        for (int i = 0; i < ganjil.length; i++) {//melakukan perulangan sebanyak panjang array ganjil
            System.out.print(" ,"+ganjil[i]);
        }
        
        System.out.println("");//memberikan baris baru
        
        //menyampilkan array genap
        System.out.println("Genap:");
        for (int i = 0; i < genap.length; i++) {//melakukan perulangan sebanyak panjang array genap
            System.out.print(" ,"+genap[i]);
        }
    }//akhir program yang dijalankan
}//akhir class Soal5
