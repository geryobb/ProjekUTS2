
package Modul17;
import java.util.Scanner;//mengimpor objek scanner 
public class Soal2 {//awal class Soal2
    public static void main(String[] args) {//awal program yang akan dijalankan
        //deklarasi variabel n
        int n;
        
        //meminta input n dari pengguna menggunakan method bacaInput()
        n = bacaInput("Masukkan nilai n: ");
        
        //metode combinasi (n,r)--> calls the faktorial func for r colums(n rows, r coloums)
        //technically i don't need r because i make the full triangle and the role of r is used up by for(j) loop
        for (int i = 0; i <= n; i++) {//melakukan perulangan sebanyak n+1 kali
            for (int j = 0; j <= n-i; j++) {//melakukan perulangan sebanyak n kali
                System.out.print(" ");//menampilkan spasi
            }
            for (int j = 0; j <= i; j++) {//melakukan perulangan sebanyak j+1 kali
                System.out.print(combinasi(i,j));//menampilkan hasil dari method combinasi dengan parameter i dan j secara urut
                System.out.print(" ");//menampilkan spasi
            }
            System.out.println();//memberikan baris baru
        }
    }//akhir program yang dijalankan
    
    //method faktorial mengembalikan nilai bertipe long dan menerima parameter x
    static long faktorial(int x){
        long hasilFaktorial = 1;//deklarasi dan inisialisasi variabel hasilFaktorial
        if(x == 0){//apakah nilai x < 0
            return 1;//jika benar mengembalikan nilai 1
        } else {//jika salah:
            for (int i = 1; i <= x; i++) {//melakukan perulangan sebanyak x kali
                hasilFaktorial = hasilFaktorial*i;//rumus faktorial 
            }
        }
        return hasilFaktorial;//mengembalikan nilai dalam variabel hasilFaktorial
    }
    //method combinasi mengembalikan nilai bertipe long dan menerima parameter rows, colums
    static long combinasi(int rows, int colums){
        long kombinasi = faktorial(rows)/(faktorial(rows-colums)*faktorial(colums));//menghitung kombinasi dari rows dan colums
        return kombinasi;//mengembalikan nilai dalam variabel kombinasi
    }
    //method bacaInput mengembalikan nilai bertipe int dan menerima parameter word
    static int bacaInput(String word){
        Scanner dante = new Scanner(System.in);//mengeimplementasikan scanner untuk menerima input pengguna
        int input;//deklarasi variabel input
        do{//lakukan perintah berikut:
            //meminta nilai yang akan disimpan dalam variabel input
            System.out.print(word);
            input = dante.nextInt();
            if (input < 0){//apakah nilai input < 0
                System.out.println("Nilai n tidak boleh negatif!");//jika benar, tampilkan text tersebut
            }
        } while(input < 0);//selama input < 0
        return input;//kembalikan nilai dalam variabel input
    }
}//akhir class Soal2
