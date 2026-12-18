public abstract class Item {

    private String type;

    public Item(String type) {
        this.type = type;
    }

    public abstract void apply(Player player);

    public void display() {
        System.out.println("\t" + type);
    }

    public String getType() {
        return type;
    }
}
