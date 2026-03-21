public class Czytelnik {
    public String imie;
    public String nazwisko;
    public int wiek;

    public Czytelnik(String imie, String nazwisko, int wiek) {
        this.imie = imie;
        this.nazwisko = nazwisko;
        this.wiek = wiek;
    }

    public void wypiszInfo() {
        System.out.println("Czytelnik: " + imie + " " + nazwisko + ", Wiek: " + wiek);
    }

    public void wypozyczKsiazke(Ksiazka ksiazka) {
        System.out.println(this.imie + " wypozycza ksiazke: " + ksiazka.tytul);
        ksiazka.wypozycz();
    }
}
