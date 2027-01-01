public class Food extends MenuItem {
    public Food(String name, int price) { super(name, price); }
    @Override public String getCategory() { return "Makanan"; }
}
