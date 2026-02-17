public class Main {
    public static void main(String[] args) {
        Buku buku1 = new Buku("Pemrograman Java", "Andi", 2024, 350, "Informatika");
        buku1.displayInfo();

        Buku buku2 = new Buku("", "Budi", 2023, 400, "Erlangga");
        buku2.displayInfo();
    }
}