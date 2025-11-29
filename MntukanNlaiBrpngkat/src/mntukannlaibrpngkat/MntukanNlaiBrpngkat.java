
package mntukannlaibrpngkat;

import java.util.Scanner;

class pangkat{
    int a, b;
    
    pangkat(int a, int b){
        this.a = a;
        this.b = b;
    }
    
    int HitungPangkat(){
            int hasil = 1;
            for(int i = 0; i < b; i++){
                hasil*=a;
            }
            return hasil;
        }
}
public class MntukanNlaiBrpngkat {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.print("Masukan Angka : ");
        int a = input.nextInt();
        
        System.out.print("Masukan Pangkat : ");
        int b = input.nextInt();
        
        pangkat P = new pangkat(a,b); 
        System.out.println("Hasilnya : " + P.HitungPangkat());
    }
    
}
