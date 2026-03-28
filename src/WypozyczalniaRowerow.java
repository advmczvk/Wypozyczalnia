import java.util.ArrayList;
import java.util.Objects;

public class WypozyczalniaRowerow {
    private String nazwa;
    private ArrayList<Rower> rowery;
    private ArrayList<KlientWypozyczalni> klienci;

    public WypozyczalniaRowerow(String nazwa) {
        this.nazwa = nazwa;
        this.rowery = new ArrayList<>();
        this.klienci = new ArrayList<>();
    }

    public void dodajRower(Rower rower) {
        this.rowery.add(rower);
    }

    public void dodajKlienta(KlientWypozyczalni klienta) {
        this.klienci.add(klienta);
    }

    public Rower znajdzRowerPoNrSeryjnym(String nrSeryjny) {
        for(int i = 0; i < this.rowery.size(); i++) {
            Rower r = this.rowery.get(i);
            if(Objects.equals(r.getNumerSeryjny(), nrSeryjny)) {
                return r;
            }
        }

        return null;
    }

    public void wypiszDostepneRowery() {
        System.out.println("Dostępne rowery:");
        for(Rower r : this.rowery) {
            if(r.getDostepny()) {
                System.out.println(r);
            }
        }
    }

    public static double obliczKoszt(double stawkaZaGodzine, int liczbaGodzin) {
        return stawkaZaGodzine * liczbaGodzin;
    }

    @Override
    public String toString() {
        return this.nazwa + "\nRowery: " + this.rowery + " Klienci: " + this.klienci;
    }
}
