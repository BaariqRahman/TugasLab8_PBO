
package nilaidariconstructor;

class nilai{
    int[] data;
    
    nilai(int[] data){
        this.data = data;
    }
    
    Hitung rataRata(){
        
        int total = 0;
        for(int x : data){
            total += x;
        }
        return new Hitung((double) total / data.length);
    }
}    

class Hitung {
    double hasil;
    Hitung(double hasil){
        this.hasil = hasil;
    }
}

public class NilaiDariConstructor {
    public static void main(String[] args) {
        
        int[] arr = {80, 90, 70, 85}; 
        
        nilai n = new nilai(arr);
        Hitung h = n.rataRata();
        
        System.out.println("Rata-rata : " + h.hasil);
        
    }
    
}
