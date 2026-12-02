/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modul14;
import java.util.Scanner;//mengimpor objek scanner
//Soal 4
//mulai
//    deklarasi double max = 0, min = 1000000, rentang, rataRata, varians, standarDeviasi, data, totalData = 0, totalData2 = 0
//    deklarasi double max = negative infinity
//    deklarasi double mmin = positive infinity
//    deklarasi int banyakData, i = 1
//
//    do
//        meminta banyakData
//    while (banyakData < 0)
//
//    do
//        meminta data
//
//        if (max < data)
//            max = data
//        }
//
//        if (min > data)
//            min = data
//        }
//
//        totalData += data
//        totalData2 += (data * data)
//        i++
//    while (i <= banyakData)
//
//    rataRata = totalData / banyakData
//    varians = (totalData2 - (banyakData * (rataRata * rataRata))) / banyakData
//    standarDeviasi = akar(varians)
//    rentang = max - min
//
//    tampilkan "Data terbesar = " + max
//    tampilkan "Data terkecil = " + min
//    tampilkan "Rentang data = " + rentang
//    tampilkan "Rata-rata data = " + rataRata
//    tampilkan "Varians = " + varians
//    tampilkan "Standar deviasi = " + standarDeviasi
//akhir
public class Soal4 {//awal class Soal4
    public static void main(String[] args) {//awal program yang akan dijalankan
        
        //deklarasi variabel berikut sebagai double dengan nilai tertentu dan banyakData sebagai integer
        double rentang, rataRata, varians, standarDeviasi, data, totalData=0,totalData2=0;
        double max=Double.NEGATIVE_INFINITY;
        double min=Double.POSITIVE_INFINITY; 
        int banyakData, i=1;
        
        //mengimplementasikan Scanner supaya pengguna bisa menginputkan data yang mereka inginkan
        Scanner dante = new Scanner(System.in);
        
        do{//lalukan pernyataan berikut ini
            
            //meminta input dari pengguna kemudian menyimpannya kedalam variabel banyakData
            System.out.print("Masukkan banyak data yang akan diperoleh: ");
            banyakData = dante.nextInt();
        }while(banyakData<0);//selama banyakData<0
        
        do{//lalukan pernyataan berikut ini
            
            //meminta input dari pengguna kemudian menyimpannya kedalam variabel data
            System.out.print("Masukkan data ke-"+i+" :");
            data = dante.nextDouble();
            
            if(max<data){//apakah max<data
                max=data;//jika benar, simpan data kedalam max
            }
            if(min>data){//apakah min>data
                min = data;//jika benar, simpan data kedalam min
            }
            
            totalData += data;//menghitung total data
            totalData2 += data*data;//menghitung total data kuadrat
            i++;//i+1
            
        }while(i<=banyakData);//selama i<=banyakData
        
        rataRata = totalData/banyakData;//menghitung rata-rata
        varians = ((totalData2)-(banyakData*rataRata*rataRata))/banyakData;//menghitung varians
        standarDeviasi = Math.sqrt(varians);//menghitung standar deviasi
        rentang = max-min;//menghitung rentang
        
        //menampilkan hasil perhitungan statistik
        System.out.println("Data terbesar = "+max);
        System.out.println("Data terkecil = "+min);
        System.out.println("Rentang data = "+rentang);
        System.out.println("Rata-rata data = "+rataRata);
        System.out.println("Varians = "+varians);
        System.out.println("Standar deviasi = "+standarDeviasi);
        
        dante.close();//menutup atau mengakhiri scanner
    }//akhir program yang dijalankan
}//akhir class Soal4
