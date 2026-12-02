/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modul18;

/**
 *
 * @author ASV
 */
public class Soal4 {//awal class Soal4
    public static void main(String[] args) {//awal program yang dijalankan
        //deklarasi dan inisialisasi array berikut:
        int[] usia1 = {18, 39, 45, 50, 65, 70, 90 };
        int[] usia2 = {20, 32, 54, 66, 75, 80, 85, 89, 90, 95, 96 };
        int[] usiaGabung = new int[usia1.length + usia2.length];//deklarasi array usiaGabung memiliki jumlah elemen = panjang array usia1 + panjang array usa2
        
        int i = 0, j = 0, k = 0;//deklarasi dan inisialisasi variabel berikut
        
        while (i < usia1.length && j < usia2.length){//melakukan perulangan selama i < panjang usia1 dan j < panjang usia2
            if (usia1[i] < usia2[j]){//apakah elemen ke-i pada array usia1 < elemen ke-j pada array usia2
                usiaGabung[k] = usia1[i];//jika benar, elemen ke-k pada array usiaGabung = elemen ke-i pada array usia1
                i++;//i + 1
            } else {//jika salah
                usiaGabung[k] = usia2[j];//elemen ke-k pada array usiaGabung = elemen ke-j pada array usia2
                j++;//j + 1
            }
            k++;//k + 1
        }
        
        while (i < usia1.length){//melakukan peruangan selama i < panjang usia1
            usiaGabung[k] = usia1[i];//elemen ke-k pada array usiaGabung = elemen ke-i pada array usia1
            i++;//i + 1
            k++;//k + 1
        }
        
        while (j < usia2.length){//melakukan perulangan selama j < panjang usia2
            usiaGabung[k] = usia2[j];//elemen ke-k pada array usiaGabung = elemen ke-j pada array usia2
            j++;//j + 1
            k++;//k + 1
        }
        
        System.out.print("Array gabung:");
        for (int l = 0; l < usiaGabung.length; l++) {//melakukan perulangan sebanyak panjang array usiaGabung
            System.out.print(usiaGabung[l]+" ,");//menampilkan array gabung 
        }
    }//akhir program yang dijalankan
}//akhir class Soal4
