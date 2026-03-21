public class Main {
    public static void main(String[] args) {
        // Завдання 1: Книги
        Ksiazka k1 = new Ksiazka("Wiedzmin", "Andrzej Sapkowski", 300, true);
        Ksiazka k2 = new Ksiazka("Harry Potter", "J.K. Rowling", 400, true);
        
        System.out.println("--- Informacja o ksiazkach ---");
        k1.wypiszInfo();
        k2.wypiszInfo();

        // Завдання 2: Читач
        System.out.println("\n--- Informacja o czytelniku ---");
        Czytelnik c1 = new Czytelnik("Ivan", "Ivanov", 20);
        c1.wypiszInfo();

        // Завдання 3: Поєднання
        System.out.println("\n--- Test powiazania ---");
        c1.wypozyczKsiazke(k1);
        k1.wypiszInfo(); // Тепер має бути "Dostepna: Nie"
    }
}
