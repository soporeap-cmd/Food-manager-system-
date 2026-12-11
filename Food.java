
public class Food extends Menu {

    private String foodType;

    public Food(int id, String name, double price, String foodType) {
        super(id, name, price, "Food");
        this.foodType = foodType;
    }

    public String getFoodType() {
        return foodType;
    }

    @Override
    public void displayInfo() {
        System.out.printf( "%-5d %-20s $%-9.2f %-15s%n",getId(), getName(), getPrice(), foodType );
    }
}
