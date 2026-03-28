import java.util.Objects;

public class KlientWypozyczalni {
    private int idKlienta;
    private String imie;
    private String nazwisko;
    private String telefon;
    private static int liczbaKlientow = 0;

    public KlientWypozyczalni(int idKlienta, String imie, String nazwisko, String telefon) {
        this.idKlienta = idKlienta;
        this.imie = imie;
        this.nazwisko = nazwisko;
        this.telefon = telefon;
        liczbaKlientow++;
    }

    public String getImieINazwisko() {
        return this.imie + " " + this.nazwisko;
    }

    public static int getLiczbaKlientow() {
        return liczbaKlientow;
    }

    @Override
    public String toString() {
        return "KlientWypozyczalni{" +
                "idKlienta=" + idKlienta +
                ", imie='" + imie + '\'' +
                ", nazwisko='" + nazwisko + '\'' +
                ", telefon='" + telefon + '\'' +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        KlientWypozyczalni that = (KlientWypozyczalni) o;
        return idKlienta == that.idKlienta;
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(idKlienta);
    }
}
