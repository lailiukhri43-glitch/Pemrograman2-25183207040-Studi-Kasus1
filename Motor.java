public class Motor extends Kendaraan{
    public Motor(String platNomor, String merk, double tarifPerHari) {
        super(platNomor, merk, tarifPerHari);
    }

    @Override
    public double hitungBiayaSewa(int hari) {
        double total=getTarifPerHari() * hari;
        
        if (hari >= 3){
            total=total - (total *0.10);
        }
        return total;
    }
}
