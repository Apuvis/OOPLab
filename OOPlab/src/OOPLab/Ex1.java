package OOPLab;

//inşaata yeni kayıt olan işçilerin verilerini alan bir kod

class sirketpersonel
{
    String isim;
    int maas;
    
    public void bilgiyazdir()
    {
        System.out.println("Isim:" + isim);
        System.out.println("Maas:" + maas);
    }                                       
    
}

class muhendisler extends sirketpersonel
{
    String alan;
    
    @Override
    public void bilgiyazdir()
    {
        super.bilgiyazdir();
        System.out.println("Isim:" + isim);
        System.out.println("Maas:" + maas);
        System.out.println("Alan:"+ alan);
    } 
}

class harfiyatcilar extends sirketpersonel
{
    String kullandigiarac;
    
    @Override
    public void bilgiyazdir()
    {
        super.bilgiyazdir();
        System.out.println("Isim:" + isim);
        System.out.println("Maas:" + maas);
        System.out.println("Arac:"+ kullandigiarac);
    } 
    
}

class yoneticiler extends sirketpersonel
{
    String konum;
    
    @Override
    public void bilgiyazdir()
    {
        super.bilgiyazdir();
        System.out.println("Isim:" + isim);
        System.out.println("Maas:" + maas);
        System.out.println("Konum:"+ konum);
    } 
}

public class Ex1 
{
    public static void main(String[] args) 
    {                                       
        muhendisler per1 = new muhendisler();
                                                
        per1.isim = "Omar";
        per1.alan = "Bilgisayar Muhendisligi";
        per1.maas = 363636;
        
        harfiyatcilar per2 = new harfiyatcilar();
        
        per2.isim = "Ahmad";
        per2.kullandigiarac = "Kamyon";
        per2.maas= 30000;
        
        yoneticiler per3 = new yoneticiler();
        per3.isim = "Muhammad";
        per3.konum = "CEO";
        per3.maas = 1000000000;
        
        per1.bilgiyazdir();
        per2.bilgiyazdir();
        per3.bilgiyazdir();
    }
}
