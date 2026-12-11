public class Drink extends Menu {

    private String drinkSize;

    public Drink(int id, String name,double price, String drinkSize) {
        super(id, name, price, "Drink"); //use super cuz info of drink is from 2nd file(Menu file)
        this.drinkSize = drinkSize;
    }

    public String getDrinkSize() {
        return drinkSize;
    }

    @Override
    public void displayInfo() {
        System.out.printf("%-5d %-20s $%-9.2f %-15s%n", getId(), getName(), getPrice(), drinkSize);
    }

}
