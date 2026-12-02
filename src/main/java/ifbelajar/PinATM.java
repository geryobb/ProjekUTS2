package ifbelajar;
import java.util.Scanner;

public class PinATM {
    public static void main(String[] args) {
        Scanner dante = new Scanner(System.in);
        int pinATM = 123456;
        int percobaan = 0;

        //versi while loop
        /*while (percobaan<3){
            System.out.println("Masukkan PIN ATM anda: ");
            int tebakan = dante.nextInt();
            if (tebakan==pinATM){
                System.out.println("TEBAKAN ANDA BENAR!");
                break;
            }
            percobaan++;
            }*/

        //versi for loop
        for (int i = 0; i < 3; i++) {
            System.out.println("Masukkan PIN ATM anda: ");
            int tebakan = dante.nextInt();
            if (tebakan==pinATM){
                System.out.println("TEBAKAN ANDA BENAR!");
                break;
            }
        }
    }
}
