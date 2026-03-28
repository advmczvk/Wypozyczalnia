public class Main {
    public static void main(String[] args) {
        WypozyczalniaRowerow wypozyczalnia = new WypozyczalniaRowerow("Rower na Rogu");

        Rower r1 = new Rower("RB-101", "City One", "miejski", 12.5, true);
        Rower r2 = new Rower("RB-102", "Urban Pro", "miejski", 14.0, true);
        Rower r3 = new Rower("RB-103", "Trail Mini", "trekking", 18.0, false);

        KlientWypozyczalni k1 = new KlientWypozyczalni(1, "Anna", "Kowalska", "500600700");
        KlientWypozyczalni k2 = new KlientWypozyczalni(2, "Marek", "Nowak", "501601701");

        wypozyczalnia.dodajRower(r1);
        wypozyczalnia.dodajRower(r2);
        wypozyczalnia.dodajRower(r3);

        wypozyczalnia.dodajKlienta(k1);
        wypozyczalnia.dodajKlienta(k2);

        System.out.println(wypozyczalnia);
        wypozyczalnia.wypiszDostepneRowery();

        System.out.println("Koszt 3 godzin: " + WypozyczalniaRowerow.obliczKoszt(r1.getStawkaZaGodzine(), 3));
        System.out.println("Liczba rowerów: " + Rower.getLiczbaUtworzonychRowerow());
        System.out.println("Liczba klientów: " + KlientWypozyczalni.getLiczbaKlientow());

        System.out.println(r1);
        System.out.println(k1);
        System.out.println("Czy r1 i nowy obiekt z tym samym numerem są równe?");
        System.out.println(r1.equals(new Rower("RB-101", "Inny model", "miejski", 10.0, true)));
    }
}
