/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modul16;
import java.util.Scanner;//mengimpor objek scanner
//Soal 2
//mulai
//    deklarasi int usia, N, underEqual20, underEqual40, underEqual60, underEqual80, underEqual100
//
//    do
//        meminta N
//        if (N <= 0)
//            tampilkan "Invalid penduduk"
//        }
//    while (N <= 0)
//
//    for (int i = 1; i <= N; i++)
//        meminta usia
//
//        if (usia <= 20)
//            underEqual20++
//        else if (usia <= 40)
//            underEqual40++
//        else if (usia <= 60)
//            underEqual60++
//        else if (usia <= 80)
//            underEqual80++
//        else
//            underEqual100++
//        }
//    }
//
//    tampilkan "Distribusi usia penduduk di atas adalah: "
//
//    tampilkan "0-20: "
//    for (int j = 0; j < underEqual20; j++)
//        tampilkan "*"
//    }
//    barisBaru()
//
//    tampilkan "21-40: "
//    for (int i = 0; i < underEqual40; i++)
//        tampilkan "*"
//    }
//    barisBaru()
//
//    tampilkan "41-60: "
//    for (int i = 0; i < underEqual60; i++)
//        tampilkan "*"
//    }
//    barisBaru()
//
//    tampilkan "61-80: "
//    for (int i = 0; i < underEqual80; i++)
//        tampilkan "*"
//    }
//    barisBaru()
//
//    tampilkan "81-100: "
//    for (int i = 0; i < underEqual100; i++)
//        tampilkan "*"
//    }
//    barisBaru()
//akhir
public class Soal2 {//awal class Soal2
    public static void main(String[] args) {//awal program yang akan dijalankan
        
        //mengimplementasikan Scanner supaya pengguna bisa menginputkan data yang mereka inginkan
        Scanner dante = new Scanner(System.in);
        
        //deklarasi variabel berikut sebagai int
        int usia, N, underEqual20=0, underEqual40=0, underEqual60=0, underEqual80=0, underEqual100=0;
        
        do{//lakukan pernyataan berikut
            //meminta input dari pengguna kemudian menyimpannya kedalam variabel N
            System.out.print("Masukkan jumlah penduduk: ");
            N = dante.nextInt();
           
            if(N<=0){//apakah N<=0
                System.out.println("Invalid penduduk");//jika benar, tampilkan "Invalid penduduk"
            }
        } while(N<=0);//melakukan perulangan selama N<=0
        
        for (int i = 1; i <= N; i++) {//melakukan perulangan selama i<=N
            
            //meminta input dari pengguna kemudian menyimpannya kedalam variabel usia
            System.out.print("Usia warga ke-"+i+" : ");
            usia = dante.nextInt();
            
            if(usia<=20){//apakah usia<=20
                underEqual20++;//jika benar, underEqual20 + 1
            } else if(usia<=40){//jika salah, apakah usia<=40
                underEqual40++;//jika benar, underEqual40 + 1
            } else if (usia<=60){//jika salah, apakah usia<=60
                underEqual60++;//jika benar, underEqual60 + 1
            } else if (usia<=80){//jika salah, apakah usia<=80
                underEqual80++;//jika benar, underEqual80 + 1
            } else {//jika salah, underEqual100 + 1
                underEqual100++;
            }
        }
        System.out.println("Distribusi usia penduduk di atas adalah: ");//tampilkan "Distribusi usia penduduk di atas adalah: "
        
        //tampilkan "0-20"
        System.out.print("0-20: ");
        //tampilkan * selama j < underEqual20
        for (int j = 0; j < underEqual20; j++){
                System.out.print("*");
        }
        //tampilkan pada baris berikutnya
        System.out.println();
        
        //tampikan "21-40"
        System.out.print("21-40: ");
        //tampilkan * selama i < underEqual40
        for (int i = 0; i < underEqual40; i++) {
            System.out.print("*");
        }
        //tampilkan pada baris berikutnya
        System.out.println();
        
        //tampilkan "41-60"
        System.out.print("41-60: ");
        //tampilkan * selama i < underEqual60
        for (int i = 0; i < underEqual60; i++) {
            System.out.print("*");
        }
        //tampilkan pada baris berikutnya
        System.out.println();
        
        //tampilkan "61-80"
        System.out.print("61-80: ");
        //tampilkan * selama i < underEqual80
        for (int i = 0; i < underEqual80; i++) {
            System.out.print("*");
        }
        //tampilkan pada baris berikutnya
        System.out.println();
        
        //tampilkan "81-100"
        System.out.print("81-100: ");
        //tampilkan * selama i < underEqual00
        for (int i = 0; i < underEqual100; i++) {
            System.out.print("*");
        }
        //tampilkan pada baris berikutnya
        System.out.println();
        
        //tutup atau akhiri scanner
        dante.close();
    }//akhir program yang dijalankan
}//akhir class Soal2
