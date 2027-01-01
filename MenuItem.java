public abstract class MenuItem {
    private final String name;
    private int price;

    protected MenuItem(String name, int price) {
        if (name == null || name.isBlank() || name.contains(";"))
            throw new IllegalArgumentException("Nama kosong atau memakai ';'");
        this.name = name.trim();
        setPrice(price);
    }
    public String getName() { return name; }
    public int getPrice() { return price; }
    public void setPrice(int price) {
        if (price <= 0) throw new IllegalArgumentException("Harga harus lebih dari 0");
        this.price = price;
    }
    public abstract String getCategory();
    public String toFileLine() { return getCategory() + ";" + name + ";" + price; }
}
