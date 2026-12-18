public class Mobil extends Kendaraan {
    private boolean pakaiSopir;
    
    public Mobil(String platNomor, String merk, double tarifPerHari, boolean pakaiSopir){
        super(platNomor, merk, tarifPerHari);
        this.pakaiSopir=pakaiSopir;
    }

    @Override
    public double hitungBiayaSewa(int hari) {
        double total=getTarifPerHari() * hari;
        
        if (pakaiSopir){
            total=total + (150000 * hari);            
        }
        return total;
    }
    public boolean isPakaiSopir(){
        return pakaiSopir;
    }
}
