
package constructorkasir;

class Kasir{
    int harga;
    int jumlah;
    int diskon;
    
    Kasir(int harga){
        this.harga = harga;
        this.jumlah = 1;
        this.diskon = 0;
    }
    
    Kasir(int harga, int jumlah){
        this.harga = harga;
        this.jumlah = jumlah;
        this.diskon = 0;
                
    }
    
    Kasir(int harga, int jumlah, int diskon){
        this.harga = harga;
        this.jumlah = jumlah;
        this.diskon = diskon;
    }
    
    int total(){
        int total = harga * jumlah;
        return total - diskon;
    }
}

public class Constructorkasir {
    public static void main(String[] args) {
        
        Kasir k1 = new Kasir(10000);
        Kasir k2 = new Kasir(10000,3);
        Kasir k3 = new Kasir(10000, 3, 2000);
        
        System.out.println("Total K1 : " + k1.total());
        System.out.println("Total K2 : " + k1.total());
        System.out.println("Total K3 : " + k1.total());
    }
    
}
