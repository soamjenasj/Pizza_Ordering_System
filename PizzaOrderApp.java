import java.util.Scanner;

class Pizza {
    String size;
    int basePrice;
    boolean extraMayo;
    boolean extraSauce;
    boolean extraChilliFlakes;

    // Constructor
    Pizza(String size) {
        this.size = size;

        if (size.equalsIgnoreCase("small")) {
            basePrice = 99;
        } else if (size.equalsIgnoreCase("medium")) {
            basePrice = 149;
        } else if (size.equalsIgnoreCase("large")) {
            basePrice = 199;
        } else {
            System.out.println("Invalid size selected!");
        }
    }

    void addExtraMayo() {
        extraMayo = true;
        basePrice += 10;
    }

    void addExtraSauce() {
        extraSauce = true;
        basePrice += 10;
    }

    void addChilliFlakes() {
        extraChilliFlakes = true;
        basePrice += 10;
    }

    void getBill() {
        System.out.println("\n----- BILL -----");
        System.out.println("Pizza Size: " + size);
        if (extraMayo) System.out.println("Extra Mayonnaise added: 10");
        if (extraSauce) System.out.println("Extra Sauce added: 10");
        if (extraChilliFlakes) System.out.println("Extra Chilli Flakes added: 10");
        System.out.println("Total Price: " + basePrice);
        System.out.println("----------------");
    }
}

public class PizzaOrderApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Choose Pizza Size (Small / Medium / Large): ");
        String size = sc.nextLine();

        Pizza pizza = new Pizza(size);

        System.out.println("Add Extra Mayonnaise? (yes/no): ");
        if (sc.nextLine().equalsIgnoreCase("yes")) {
            pizza.addExtraMayo();
        }

        System.out.println("Add Extra Sauce? (yes/no): ");
        if (sc.nextLine().equalsIgnoreCase("yes")) {
            pizza.addExtraSauce();
        }

        System.out.println("Add Extra Chilli Flakes? (yes/no): ");
        if (sc.nextLine().equalsIgnoreCase("yes")) {
            pizza.addChilliFlakes();
        }

        pizza.getBill();

        sc.close();
    }
}