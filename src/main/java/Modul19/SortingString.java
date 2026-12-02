/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modul19;
import java.util.Scanner;//mengimpor objek scanner
public class SortingString {//awal class SortingString
    public static void main(String[] args) {//awal program yang akan dijalankan
        Scanner dante = new Scanner(System.in);//mengimplementasikan scanner 
        int n;//deklarasi nilai n untuk menentukan panjang atau jumlah elemen
        do {//melakukan perintah berikut:
            //memminta input variabel n 
            System.out.println("Masukkan jumlah elemen (n)");
            n = dante.nextInt();
            if (n < 0){//apakah n < 0 
                System.out.println("n tidak boleh negatif!");//jika benar, tampilkan peringatan
            }
        } while (n < 0);//melakukan perulangan selama n < 0
        
        dante.nextLine();//menerima \n dante.nextInt()
        
        String[] data = new String[n];//deklarasi array data dan mengalokasikan panjang array sebanyak n elemen
        //meminta input string untuk array data
        System.out.println("Masukkan string: ");
        for (int i = 0; i < n; i++){
            data[i] = dante.nextLine();
        }
        
        //menduplikat array untuk ketika sorting algoritma
        String[] a = data.clone();
        String[] b = data.clone();
        String[] c = data.clone();
        
        bubbleSort(a);//memanggil metode bubbleSort dengan parameter array a
        System.out.println("");
        selectionSort(b);//memanggil metode selectionSort dengan parameter array b
        System.out.println("");
        insertionSort(c);//memanggil metode insertionSort dengan parameter array c
        
    }//akhir program yang dijalankan
    
    static void bubbleSort (String[] array){//deklarasi metode bubbleSort yang menerima parameter array of string
        int n = array.length;//menyimpan panjang array atau jumlah elemen
         int swap = 0;//menghitung jumlah pertukaran 
         int comp = 0;//menghitung jumlah perbandingan
         System.out.println("bubble: ");
            for (int i = 0; i < n-1; i++) {//melakukan perulangan sebanyak n - 1 kali
               boolean swapped = false;//variabel untuk mengecek apakah array telah urut
                for (int j = 0; j < n - 1 - i; j++) {//melakukan perulangan sebanyak n -1 - i
                    comp++;//menambah variabel penghitung setiap kali melakukan perbandingan
                    if (array[j].compareTo(array[j+1]) > 0){//apakah array[j] lebih besar dari array[j+1]
                        String temp = array[j];//menyetor array[j] ke variabel sementara
                        array[j] = array[j+1];//menukar array[j] dengan array[j+1]
                        array[j+1] = temp;//menggantikan array[j+1] dengan variabel sementara
                        swapped = true;//menandakan bahwa array belum urut
                        swap++;//menambah variabel penghitung setiap kali melakukan pertukaran 
                        printArray(array);//menampilkan array setelah 1 pass
                    }
                }
                if(!swapped) break;//jika tidak terjadi pertukaran (array sudah urut) maka keluar dari loop
           }
            System.out.println("Hasil Akhir: ");//menampilkan hasil akhir array
            printArray(array);//menampilkan array yang telah di sort
            System.out.println("Hitungan perbandingan: "+comp);//menampilkan jumlah perbandingan
            System.out.println("Hitungan swap: "+swap);//menampilkan jumlah pertukaran
    }
    static void selectionSort (String[] array){//deklarasi metode selectionSort yang menerima parameter array of strings
        int n = array.length;//menyimpan panjang array atau jumlah elemen
        int swap = 0;//menghitung jumlah pertukaran
        int comp = 0;//menghitung jumlah perbandingan
        System.out.println("selection: ");
            for (int i = 0; i < n-1; i++) {//melakukan perulangan sebanyak n - 1 kali
                int minIndex = i;//menyimpan index dengan elemen terkecil
                for (int j = i+1; j < n; j++) {//melakukan perulangan selama j < n
                    comp++;//menambah variabel penghitung jumlah perbandingan
                    if (array[j].compareTo(array[minIndex]) < 0){//apakah array[j] lebih kecil dari array[minIndex]
                        minIndex = j;//menyetor index j ke variabel minIndex
                    }
                }
                if (minIndex != i){//apakah index minIndex != i
                        String temp = array[i];//menyimpan array[i] ke variabel sementara
                        array[i] = array[minIndex];//menukar array[i] dengan array[minIndex]
                        array[minIndex] = temp;//menggantikan array[minIndex] dengan variabel sementara
                        swap++;//menambahkan variabel penghitung setiap kali melakukan pertukaran
                        printArray(array);//menampilkan array
                    }
            }
            System.out.println("Hasil Akhir: ");//menampilkan hasil akhir array
            printArray(array);//menampilkan array yang telah di sort
            System.out.println("Hitungan perbandingan: "+comp);//menampilkan jumlah perbandingan yang dilakukan
            System.out.println("Hitungan swap: "+swap);//menampilkan jumlah pertukaran yang dilakukan
    }
    static void insertionSort (String[] array){//deklarasi metode insertionSort yang menerima parameter array of strings
        int shift = 0;//menghitung jumlah pergeseran
        int comp = 0;//menghitung jumlah perbandingan
        int n = array.length;//menyimpan panjang array atau jumlah elemen
        System.out.println("insertion: ");
            for (int i = 1; i < n; i++) {//melakukan perulangan sebanyak n-1 kali
                String key = array[i];//menyetor array[i] sebagai key
                int j = i - 1;//menginisialisasi j = i - 1
                while (j >= 0){//selama j >= 0
                    comp++;//menambahkan variabel penghitung jumlah perbandingan
                    if (array[j].compareTo(key) > 0){//apakah array[j] lebih besar dari key
                        array[j+1] = array[j];//menggeserkan array[j] ke array[j+1]
                        shift++;//menambahkan variabel penghitung jumlah pergeseran
                        j--;//mengurangi j
                    } else {
                        break;//keluar dari loop
                    }
                }
                array[j+1] = key;//menggantikan array[j+1] dengan key
                printArray(array);//menampilkan array
            }
            System.out.println("Hasil Akhir: ");//menampilkan hasil akhir array
            printArray(array);//menampilkan array yang telah di sort
            System.out.println("Hitungan perbandingan: "+comp);//menampilkan jumlah perbandingan
            System.out.println("Hitungan shift: "+shift);//menampilkan jumlah pergeseran
    }
    static void printArray (String[] array){//deklarasi metode printArray yang menerima parameter array of strings
        int n = array.length;//menyimpan panjang array atau jumlah elemen 
        //menampilkan semua elemen pada array
        for (int i = 0; i < n; i++) {
            System.out.print(array[i]+", ");
        }
        System.out.println("");
    }
}//akhir class SortingString
