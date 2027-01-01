import java.io.IOException;
import java.nio.file.*;
import java.util.*;

public class Main {
    private static final Scanner in = new Scanner(System.in);
    private static final MenuRepository repo = new MenuRepository();
    private static List<MenuItem> menu;

    public static void main(String[] args) throws IOException {
        menu = repo.load();
        while (true) {
            System.out.println("\n1. Lihat menu  2. Pesan  3. Tambah menu  4. Ubah harga  5. Hapus menu  0. Keluar");
            try {
                switch (ask("Pilih: ")) {
                    case "1" -> show();
                    case "2" -> order();
                    case "3" -> add();
                    case "4" -> { MenuItem m = pick(ask("Nomor menu: ")); m.setPrice(number("Harga baru: ")); repo.save(menu); }
                    case "5" -> { MenuItem m = pick(ask("Nomor menu: "));
                        if (ask("Hapus " + m.getName() + "? (Ya/Tidak): ").equalsIgnoreCase("Ya")) { menu.remove(m); repo.save(menu); } }
                    case "0" -> { return; }
                    default -> System.out.println("Pilihan tidak ada");
                }
            } catch (IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());
            } catch (IOException e) {
                System.out.println("Gagal menyimpan file: " + e.getMessage());
            }
        }
    }
    private static String ask(String prompt) {
        System.out.print(prompt);
        if (!in.hasNextLine()) System.exit(0);
        return in.nextLine().trim();
    }
    private static int number(String prompt) {
        try { return Integer.parseInt(ask(prompt)); }
        catch (NumberFormatException e) { throw new IllegalArgumentException("Masukkan angka bulat"); }
    }
    private static MenuItem pick(String text) {
        try { return menu.get(Integer.parseInt(text) - 1); }
        catch (NumberFormatException | IndexOutOfBoundsException e) { throw new IllegalArgumentException("Nomor menu tidak valid"); }
    }
    private static void show() {
        for (int i = 0; i < menu.size(); i++) {
            MenuItem m = menu.get(i);
            System.out.printf("%2d. %-18s %-8s Rp%,d%n", i + 1, m.getName(), m.getCategory(), m.getPrice());
        }
    }
    private static void add() throws IOException {
        String type = ask("Kategori (1=Makanan, 2=Minuman): ");
        if (!type.equals("1") && !type.equals("2")) throw new IllegalArgumentException("Kategori tidak valid");
        String name = ask("Nama: ");
        int price = number("Harga: ");
        menu.add(type.equals("1") ? new Food(name, price) : new Drink(name, price));
        repo.save(menu);
    }
    private static void order() throws IOException {
        Order order = new Order();
        show();
        while (true) {
            String choice = ask("Nomor menu (atau 'selesai'): ");
            if (choice.equalsIgnoreCase("selesai")) break;
            try { order.add(pick(choice), number("Jumlah: ")); }
            catch (IllegalArgumentException e) { System.out.println("Error: " + e.getMessage()); }
        }
        if (order.isEmpty()) return;
        String receipt = order.receipt();
        System.out.println(receipt);
        Files.writeString(Path.of("struk.txt"), receipt, StandardOpenOption.CREATE, StandardOpenOption.APPEND);
    }
}
