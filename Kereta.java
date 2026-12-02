// mencipta class dan megistiharkan pemboleh ubah
public class Kereta {
    String jenama;
    String warna;
    int tahun;
    
    //mencipta method
public void setMaklumat(String j,String w, int t){
     jenama =j;
     warna =w;
     tahun=t;
}

public void paparInfo(){

    System.out.println("Jenama:"+ jenama);
    System.out.println("Warna:"+ warna);
    System.out.println("Tahun:"+ tahun);
    
}
public static void main (String[] args){
    
    Kereta k1= new Kereta ();
    Kereta k2= new Kereta ();
    Kereta k3= new Kereta ();
    
    k1.setMaklumat("honda","biru",2020);
    k2.setMaklumat("suzuki","hijau",2019);
    k3.setMaklumat("fiat","brown",2019);
    
    k1.paparInfo ();
    System.out.println();
    k2.paparInfo ();
     System.out.println();
    k3.paparInfo ();

}
}
