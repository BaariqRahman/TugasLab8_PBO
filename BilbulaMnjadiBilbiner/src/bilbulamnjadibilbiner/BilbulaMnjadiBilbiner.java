
package bilbulamnjadibilbiner;

import java.util.Scanner;

class Biner{
    int angka;
    
    Biner(int angka){
        this.angka = angka;
    }
    
    String KonversiBiner(){
        return Integer.toBinaryString(angka);
    }
}

public class BilbulaMnjadiBilbiner {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.print("Masukan Angka : ");
        int a = input.nextInt();
        
        Biner b = new Biner(a);
        
        System.out.println("Biner dari angka yang dimasukan adalah : " + b.KonversiBiner());
    }
    
}
