import java.util.Objects;

public class Rower {
    private String numerSeryjny;
    private String model;
    private String typ;
    private double stawkaZaGodzine;
    private boolean dostepny;
    private static int liczbaUtworzonychRowerow = 0;

    public Rower(String numerSeryjny, String model, String typ, double stawkaZaGodzine, boolean dostepny) {
        this.numerSeryjny = numerSeryjny;
        this.model = model;
        this.typ = typ;
        this.stawkaZaGodzine = stawkaZaGodzine;
        this.dostepny = dostepny;
        liczbaUtworzonychRowerow++;
    }

    public String getNumerSeryjny() {
        return this.numerSeryjny;
    }

    public double getStawkaZaGodzine() {
        return this.stawkaZaGodzine;
    }

    public boolean getDostepny() {
        return this.dostepny;
    }

    public void ustawDostepny(boolean dostepny) {
        this.dostepny = dostepny;
    }

    public static int getLiczbaUtworzonychRowerow() {
        return liczbaUtworzonychRowerow;
    }

    @Override
    public String toString() {
        return "Rower{" +
                "numerSeryjny='" + numerSeryjny + '\'' +
                ", model='" + model + '\'' +
                ", typ='" + typ + '\'' +
                ", stawkaZaGodzine=" + stawkaZaGodzine +
                ", dostepny=" + dostepny +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Rower rower = (Rower) o;
        return Objects.equals(numerSeryjny, rower.numerSeryjny);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(numerSeryjny);
    }
}
