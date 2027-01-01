import java.io.IOException;
import java.nio.file.*;
import java.util.*;

public class MenuRepository {
    private final Path file = Path.of("menu.txt");

    public List<MenuItem> load() throws IOException {
        List<MenuItem> menu = new ArrayList<>();
        if (!Files.exists(file)) {
            menu.add(new Food("Nasi Goreng", 25000));
            menu.add(new Food("Ayam Bakar", 35000));
            menu.add(new Drink("Es Teh", 8000));
            menu.add(new Drink("Jus Alpukat", 18000));
            save(menu);
            return menu;
        }
        for (String line : Files.readAllLines(file)) {
            try {
                String[] p = line.split(";");
                int price = Integer.parseInt(p[2]);
                menu.add(p[0].equals("Minuman") ? new Drink(p[1], price) : new Food(p[1], price));
            } catch (RuntimeException e) {
                System.out.println("Baris menu rusak dilewati: " + line);
            }
        }
        return menu;
    }
    public void save(List<MenuItem> menu) throws IOException {
        Files.write(file, menu.stream().map(MenuItem::toFileLine).toList());
    }
}
