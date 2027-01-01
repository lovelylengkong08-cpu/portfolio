import java.util.LinkedHashMap;
import java.util.Map;

public class Order {
    private static final int SERVICE = 20_000;
    private final Map<MenuItem, Integer> lines = new LinkedHashMap<>();

    public void add(MenuItem item, int qty) {
        if (qty <= 0) throw new IllegalArgumentException("Jumlah harus lebih dari 0");
        lines.merge(item, qty, Integer::sum);
    }
    public boolean isEmpty() { return lines.isEmpty(); }
    public long subtotal() {
        return lines.entrySet().stream()
                .mapToLong(e -> (long) e.getKey().getPrice() * e.getValue()).sum();
    }
    public String receipt() {
        StringBuilder s = new StringBuilder("\n========== STRUK ==========\n");
        lines.forEach((m, q) -> s.append(String.format("%-18s x%d  Rp%,d%n",
                m.getName(), q, (long) m.getPrice() * q)));
        long sub = subtotal();
        if (sub > 50_000)
            lines.keySet().stream().filter(m -> m instanceof Drink).findFirst()
                 .ifPresent(d -> s.append("Bonus: 1 ").append(d.getName()).append(" gratis\n"));
        long discount = sub > 100_000 ? sub / 10 : 0;
        long tax = (sub - discount) / 10;
        s.append(String.format("Subtotal : Rp%,d%n", sub));
        s.append(String.format("Diskon   : Rp%,d%n", discount));
        s.append(String.format("Pajak 10%%: Rp%,d%n", tax));
        s.append(String.format("Layanan  : Rp%,d%n", SERVICE));
        s.append(String.format("TOTAL    : Rp%,d%n", sub - discount + tax + SERVICE));
        return s.toString();
    }
}
