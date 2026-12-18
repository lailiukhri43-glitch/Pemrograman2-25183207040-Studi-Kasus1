import java.util.ArrayList;

public class MainClass {
    public static void main(String[] args) {
        
        ArrayList<Kendaraan> daftarKendaraan=new ArrayList<>();
        
        Mobil mobil=new Mobil(
                "L 2410 AY", "avanza", 350000, true 
        );
        Motor motor=new Motor(
                "L 1006 LI", "Stylo", 80000 
        );
        
        daftarKendaraan.add(mobil);
        daftarKendaraan.add(motor);
        
        int[] lamaSewa={2,3};
        
        double totalSemua=0;
        for (int i=0; i<daftarKendaraan.size(); i++){
            Kendaraan k=daftarKendaraan.get(i);
            int hari=lamaSewa[i];
            
            double biaya = k.hitungBiayaSewa(hari);

            System.out.println(
                k.getClass().getSimpleName() + " "
                + k.getMerk() + " ("
                + k.getPlatNomor() + ") - "
                + hari + " hari : Rp"
                + (int) biaya
            );
            
            totalSemua += biaya;
        }
        
        System.out.println("Total Biaya Sewa : Rp" + (int) totalSemua);
    }
    
}
