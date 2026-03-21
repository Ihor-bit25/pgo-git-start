public class Main {
    public static void main(String[] args) {
        // Створюємо три об'єкти класу Ksiazka
        Ksiazka k1 = new Ksiazka("Wiedźmin", "Andrzej Sapkowski", 300, true);
        Ksiazka k2 = new Ksiazka("Harry Potter", "J.K. Rowling", 400, true);
        Ksiazka k3 = new Ksiazka("Hobbit", "J.R.R. Tolkien", 250, false);

        // Тестуємо методи для першої книги
        System.out.println("--- Informacja o książkach ---");
        k1.wypiszInfo();
        k2.wypiszInfo();
        k3.wypiszInfo();

        System.out.println("\n--- Test wypożyczenia k1 ---");
        k1.wypozycz();
        k1.wypiszInfo();
    }
}
