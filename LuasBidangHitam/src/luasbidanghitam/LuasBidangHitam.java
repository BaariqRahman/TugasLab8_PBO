
package luasbidanghitam;

class PersegiPanjang{
    int panjang, lebar;
    
    PersegiPanjang(int p, int L){
        
        panjang = p;
        lebar = L;
    }
    
    int luas(){
        return panjang * lebar;
    }
}

public class LuasBidangHitam {
    public static void main(String[] args) {
        PersegiPanjang Luar = new PersegiPanjang(8, 5);
        PersegiPanjang Dalam = new PersegiPanjang(5, 4);
        
        int LuasHitam = Luar.luas() - Dalam.luas();
        
        System.out.println("Luas Bidang Hitam : " + LuasHitam);
    }
    
}
