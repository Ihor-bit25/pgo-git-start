public class Ksiazka {
    public String tytul;
    public String autor;
    public int liczbaStron;
    public boolean dostepna;

    public Ksiazka(String tytul, String autor, int liczbaStron, boolean dostepna) {
        this.tytul = tytul;
        this.autor = autor;
        this.liczbaStron = liczbaStron;
        this.dostepna = dostepna;
    }

    public void wypiszInfo() {
        String status = dostepna ? "Tak" : "Nie";
        System.out.println("Tytul: " + tytul + ", Autor: " + autor + ", Stron: " + liczbaStron + ", Dostepna: " + status);
    }

    public void wypozycz() {
        this.dostepna = false;
    }
}