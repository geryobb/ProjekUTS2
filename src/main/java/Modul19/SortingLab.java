/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modul19;
import java.util.Scanner;//mengimpor objek scanner
public class SortingLab {//awal class SortingLab
    public static void main(String[] args) {//awal program yang akan dijalankan
        Scanner dante = new Scanner(System.in);//mengimplementasikan scanner 
        int n;//deklarasi nilai n untuk menentukan panjang atau jumlah elemen
        do{//melakukan perintah berikut:
            //meminta input variabel n 
            System.out.println("Jumlah elemen array (n): ");
            n = bacaInput(dante);
            if (n < 0){//apakah n < 0 
                System.out.println("n tidak boleh negatif!");//jika benar, tampilkan peringatan
            }
        } while (n < 0);//melakukan perulangan selama n < 0
        
        int[] data = new int[n];//deklarasi array data dan mengalokasikan panjang array sebanyak n elemen
        //meminta input string untuk array data
        System.out.println("Input data array: ");
        for (int i = 0; i < data.length; i++) {
            data[i] = bacaInput(dante);
        }
        
        //menduplikat array untuk ketika sorting algoritma
        int[] a = data.clone();
        int[] b = data.clone();
        int[] c = data.clone();
        
        //memberikan pilihan untuk sorting secara ascending atau descending
        System.out.println("1. Ascending");
        System.out.println("2. Descending");
        System.out.println("(ketik 1 atau 2  untuk memilih)");
        int choice = bacaInput(dante);
        
        
        bubbleSort(a, choice);//memanggil metode bubbleSort dengan parameter array a dan choice
        System.out.println("");
        selectionSort(b, choice);//memanggil metode selectionSort dengan parameter array b dan choice
        System.out.println("");
        insertionSort(c, choice);//memanggil metode insertionSort dengan parameter array c dan choice
        
        
    }//akhir program yang dijalankan
    
    static void bubbleSort(int[] data, int choice){
         int n = data.length;//menyimpan panjang array atau jumlah elemen
         int swap = 0;//menghitung jumlah pertukaran
         int comp = 0;//menghitung jumlah perbandingan
         
         //soring ascending (kecil ke besar)
         if (choice == 1){
            System.out.println("bubble: ");
            for (int i = 0; i < n-1; i++) {//melakukan perulangan sebanyak n - 1 kali
               boolean swapped = false;//variabel untuk mengecek apakah array telah urut
                for (int j = 0; j < n - 1 - i; j++) {//melakukan perulangan sebanyak n -1 - i
                    comp++;//menambah variabel penghitung setiap kali melakukan perbandingan
                    if (data[j] > data[j+1]){//apakah data[j] lebih besar dari data[j+1]
                        int temp = data[j];//menyetor data[j] ke variabel sementara
                        data[j] = data[j+1];//menukar data[j] dengan data[j+1]
                        data[j+1] = temp;//menggantikan data[j+1] dengan variabel sementara
                        swapped = true;//menandakan bahwa array belum urut
                        swap++;//menambah variabel penghitung setiap kali melakukan pertukaran 
                        printArray(data);//menampilkan array
                    }
                }
                if(!swapped) break;//jika tidak terjadi pertukaran (array sudah urut) maka keluar dari loop
           }
            System.out.println("Hasil Akhir: ");//menampilkan hasil akhir array
            printArray(data);//menampilkan array yang telah di sort
            System.out.println("Hitungan perbandingan: "+comp);//menampilkan jumlah perbandingan
            System.out.println("Hitungan swap: "+swap);//menampilkan jumlah pertukaran
            }
         //sorting descending (besar ke kecil)
         if (choice == 2){
             System.out.println("bubble: ");
            for (int i = 0; i < n-1; i++) {//melakukan perulangan sebanyak n - 1 kali
                  boolean swapped = false;//variabel untuk mengecek apakah array telah urut
                   for (int j = 0; j < n - 1 - i; j++) {//melakukan perulangan sebanyak n -1 - i
                       comp++;//menambah variabel penghitung setiap kali melakukan perbandingan
                       if (data[j] < data[j+1]){//apakah data[j] lebih kecil dari data[j+1]
                           int temp = data[j];//menyetor data[j] ke variabel sementara
                           data[j] = data[j+1];//menukar data[j] dengan data[j+1]
                           data[j+1] = temp;//menggantikan data[j+1] dengan variabel sementara
                           swapped = true;//menandakan bahwa array belum urut
                           swap++;//menambah variabel penghitung setiap kali melakukan pertukaran 
                           printArray(data);//menampilkan array
                       }
             }
             if(!swapped) break;//jika tidak terjadi pertukaran (array sudah urut) maka keluar dari loop
        }
         System.out.println("Hasil Akhir: ");//menampilkan hasil akhir array
         printArray(data);//menampilkan array yang telah di sort
         System.out.println("Hitungan perbandingan: "+comp);//menampilkan jumlah perbandingan
         System.out.println("Hitungan swap: "+swap);//menampilkan jumlah pertukaran
         }
         
    }
    static void selectionSort (int[] data, int choice){
        int n = data.length;//menyimpan panjang array atau jumlah elemen
        int swap = 0;//menghitung jumlah pertukaran
        int comp = 0;//menghitung jumlah perbandingan
        //soring ascending (kecil ke besar)
        if (choice == 1){
            System.out.println("selection: ");
            for (int i = 0; i < n-1; i++) {//melakukan perulangan sebanyak n - 1 kali
                int minIndex = i;//menyimpan index dengan elemen terkecil
                for (int j = i+1; j < n; j++) {//melakukan perulangan selama j < n
                    comp++;//menambah variabel penghitung setiap kali melakukan perbandingan
                    if (data[j] < data[minIndex]){//apakah data[j] lebig kecil dari data[minIndex]
                        minIndex = j;//menyetor index j ke variabel minIndex
                    }
                }
                if (minIndex != i){//apakah index minIndex != i
                        int temp = data[i];//menyimpan data[i] ke variabel sementara
                        data[i] = data[minIndex];//menukar data[i] dengan data[minIndex]
                        data[minIndex] = temp;//menggantikan data[minIndex] dengan variabel sementara
                        swap++;//menambah variabel penghitung setiap kali melakukan pertukaran 
                        printArray(data);//menampilkan array
                    }
            }
            System.out.println("Hasil Akhir: ");//menampilkan hasil akhir array
            printArray(data);//menampilkan array yang telah di sort
            System.out.println("Hitungan perbandingan: "+comp);//menampilkan jumlah perbandingan
            System.out.println("Hitungan swap: "+swap);//menampilkan jumlah pertukaran
        }
        //sorting descending (besar ke kecil)
        if (choice == 2){
            System.out.println("selection: ");
            for (int i = 0; i < n-1; i++) {//melakukan perulangan sebanyak n - 1 kali
                int minIndex = i;//menyimpan index dengan elemen terkecil
                for (int j = i+1; j < n; j++) {//melakukan perulangan selama j < n
                    comp++;//menambah variabel penghitung setiap kali melakukan perbandingan
                    if (data[j] > data[minIndex]){//apakah data[j] lebig besar dari data[minIndex]
                        minIndex = j;//menyetor index j ke variabel minIndex
                    }
                }
                if (minIndex != i){//apakah index minIndex != i
                        int temp = data[i];//menyimpan data[i] ke variabel sementara
                        data[i] = data[minIndex];//menukar data[i] dengan data[minIndex]
                        data[minIndex] = temp;//menggantikan data[minIndex] dengan variabel sementara
                        swap++;//menambah variabel penghitung setiap kali melakukan pertukaran 
                        printArray(data);//menampilkan array
                    }
            }
            System.out.println("Hasil Akhir: ");//menampilkan hasil akhir array
            printArray(data);//menampilkan array yang telah di sort
            System.out.println("Hitungan perbandingan: "+comp);//menampilkan jumlah perbandingan
            System.out.println("Hitungan swap: "+swap);//menampilkan jumlah pertukaran
        }   
    }
    static void insertionSort (int[] data, int choice){
        int shift = 0;//menghitung jumlah pergeseran
        int comp = 0;//menghitung jumlah perbandingan
        //soring ascending (kecil ke besar)
        if (choice == 1){
            System.out.println("insertion: ");
            for (int i = 1; i < data.length; i++) {//melakukan perulangan sebanyak n-1 kali
                int key = data[i];//menyetor data[i] sebagai key
                int j = i - 1;//menginisialisasi j = i - 1
                while (j >= 0){//selama j >= 0
                    comp++;//menambah variabel penghitung setiap kali melakukan perbandingan
                    if (data[j] > key){//apakah data[j] lebih besar dari key
                        data[j+1] = data[j];//menggeserkan data[j] ke data[j+1]
                        shift++;//menambahkan variabel penghitung jumlah pergeseran
                        j--;//mengurangi j
                    } else {
                        break;//keluar dari loop
                    }
                }
                data[j+1] = key;//menggantikan data[j+1] dengan key
                printArray(data);//menampilkan array
            }
            System.out.println("Hasil Akhir: ");//menampilkan hasil akhir array
            printArray(data);//menampilkan array yang telah di sort
            System.out.println("Hitungan perbandingan: "+comp);//menampilkan jumlah perbandingan
            System.out.println("Hitungan shift: "+shift);//menampilkan jumlah pergeseran
        } 
        //sorting descending (besar ke kecil)
        if (choice == 2){
            System.out.println("insertion: ");
            for (int i = 1; i < data.length; i++) {//melakukan perulangan sebanyak n-1 kali
                int key = data[i];//menyetor data[i] sebagai key
                int j = i - 1;//menginisialisasi j = i - 1
                while (j >= 0){//selama j >= 0
                    comp++;//menambah variabel penghitung setiap kali melakukan perbandingan
                    if (data[j] < key){//apakah data[j] lebih kecil dari key
                        data[j+1] = data[j];//menggeserkan data[j] ke data[j+1]
                        shift++;//menambahkan variabel penghitung jumlah pergeseran
                        j--;//mengurangi j
                    } else {
                        break;//keluar dari loop
                    }
                }
                data[j+1] = key;//menggantikan data[j+1] dengan key
                printArray(data);//menampilkan array
            }
            System.out.println("Hasil Akhir: ");//menampilkan hasil akhir array
            printArray(data);//menampilkan array yang telah di sort
            System.out.println("Hitungan perbandingan: "+comp);//menampilkan jumlah perbandingan
            System.out.println("Hitungan shift: "+shift);//menampilkan jumlah pergeseran
        }
    }
    static void printArray (int[] data){//deklarasi metode printArray yang menerima parameter array of int
        //menampilkan semua elemen pada array
        System.out.println("Array: ");
        for (int i = 0; i < data.length; i++) {
            System.out.print(data[i]+", ");
        }
        System.out.println("");
    }
    static int bacaInput (Scanner dante){//deklarasi metode bacaInput yang mengembalikan nilai int dan menerima parameter objek scanner
        //menerima input dan mengembalian nilai tersebut
        int n = dante.nextInt();
        return n;
    }
}//akhir class SortingLab
