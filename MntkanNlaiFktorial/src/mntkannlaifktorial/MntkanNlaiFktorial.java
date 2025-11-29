
package mntkannlaifktorial;

import java.util.Scanner;

class Faktorial{
    int F;
    
    Faktorial(int F){
        this.F = F;
    }
    
    int HitungFaktorial(){
        int hasil = 1;
        for(int i = 1; i <= F; i++){
            hasil*=i;
        }
        return hasil;
    }
}
public class MntkanNlaiFktorial {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.print("Masukan Angka : ");
        int F = input.nextInt();
        
        Faktorial f = new Faktorial(F);
        System.out.println("Hasil Faktorial : " + f.HitungFaktorial());
    }
         
    
}
