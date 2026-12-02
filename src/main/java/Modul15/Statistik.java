/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modul15;
import java.util.Scanner;//mengimpor objek scanner
//Soal 2 
//mulai	
//	deklarasi double banyakData, data, totalKuadrat, totalAkar,total1/data
//	meminta banyakData
//	for(int i = 1; i<=banyakData; i++)
//		meminta data
//		totalKuadrat = totalKuadrat+(data*data)
//		totalAkar = totalAkar+(Math.sqrt(data))
//		total1/data= total1/data+(1/data)
//	tampilkan totalKuadrat
//	tampilkan totalAkar 
//	tampilkan total1/data
//akhir
public class Statistik {//awal class Ststistik
    public static void main(String[] args) {//awal program yang akan dijalankan
        
        //mengimplementasikan Scanner supaya pengguna bisa menginputkan data yang mereka inginkan
        Scanner dante = new Scanner(System.in);
        
        //deklarasi variabel berikut sebagai double
        double banyakData, data, totalKuadrat=0, totalAkar=0, total1PerData=0;
        
        //meminta input dari pengguna kemudian menyimpannya kedalam variabel banyakData
        System.out.print("Banyak data: ");
        banyakData = dante.nextDouble();
        
        for(int i = 1; i<=banyakData;i++){//lakukan perulangan selama i<banyakData
            //meminta input dari pengguna kemudian menyimpannya kedalam variabel data
            System.out.print("Data ke-"+i+": ");
            data = dante.nextDouble();
            
            totalKuadrat += data*data;//menghitung total data kuadrat
            totalAkar += Math.sqrt(data);//menghitung total akar kuadrat data
            if(data!=0){//apakah nilai data tidak sama dengan 0
                total1PerData += 1/data;//jika benar, menghitung total 1 per data
            }
        }//akhir perulangan
        
        //menampilkan hasil perhitungan 
        System.out.println("Total kuadrat data: "+totalKuadrat);
        System.out.println("Total Akar Pangkat: "+totalAkar);
        System.out.println("Total 1/data: "+total1PerData);
        
        dante.close();//menutup atau mengakhiri scanner
    }//akhir program yang dijalankan
}//akhir class Statistik
