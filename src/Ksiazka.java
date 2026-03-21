public class Ksiazka {
    // Приватні поля
    private String tytul;
    private String autor;
    private int liczbaStron;
    private boolean dostepna;

    // Конструктор, що встановлює всі поля
    public Ksiazka(String tytul, String autor, int liczbaStron, boolean dostepna) {
        this.tytul = tytul;
        this.autor = autor;
        this.liczbaStron = liczbaStron;
        this.dostepna = dostepna;
    }

    // Метод для виведення інформації
    public void wypiszInfo() {
        System.out.println("Tytuł: " + tytul + ", Autor: " + autor + 
                           ", Stron: " + liczbaStron + ", Dostępna: " + (dostepna ? "Tak" : "Nie"));
    }

    // Методи для зміни статусу доступності
    public void wypozycz() {
        dostepna = false;
    }

    public void zwroc() {
        dostepna = true;
    }
}