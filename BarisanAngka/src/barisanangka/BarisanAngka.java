
package barisanangka;

class Deret{
    void isiDeret(int[] arr){
        arr[0] = 6;
        for(int i = 1; i < arr.length; i++){
            arr[i] = arr[i - 1] * 2; 
        }
    }
}

public class BarisanAngka {
    public static void main(String[] args) {
        
        int[] deret = new int[5]; 
        
        Deret d = new Deret();
        d.isiDeret(deret);
        
        System.out.println("Menggunakan Konsep pass-by-references!");
        for(int D : deret){
            System.out.println("" + D);
            
        }
    }
    
}
