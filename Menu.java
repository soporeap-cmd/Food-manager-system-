public class Menu {
    private int id;
    private String name;
    private double price;
    private String category; //food or drink

    public void menu(int id, String name,double price, String category) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.category = category;
    }

    // Getter info
    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public String getCategory() {
        return category;
    }

    // Setter used for change its info
    public void setName(String name) {
        this.name = name;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    // Display information
    public void displayInfo() {
        System.out.printf("%-5d %-20s $%.2f%n",id, name, price);
    }
}
