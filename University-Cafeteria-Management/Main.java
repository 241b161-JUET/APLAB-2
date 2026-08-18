public class Main {

    public static void main(String[] args) {

        // Creating food items
        FoodItem pizza = new FoodItem("Pizza", 100);
        FoodItem sandwich = new FoodItem("Sandwich", 60);
        FoodItem coffee = new FoodItem("Coffee", 40);

        // Creating customers
        Student student = new Student("Rahul", 300);
        Student poorStudent = new Student("Aman", 150);
        Faculty faculty = new Faculty("Dr. Sharma", 300);

        System.out.println("===== UNIVERSITY CAFETERIA =====");

        // Runtime polymorphism
        Person p;

        // 1. Successful student purchase
        System.out.println("\n--- Student Purchase ---");

        p = student;

        try {
            p.purchase(pizza, 2);
        } catch (InsufficientBalanceException |
                 InvalidQuantityException |
                 InvalidFoodItemException e) {

            System.out.println("Error: " + e.getMessage());
        }

        // 2. Insufficient student balance
        System.out.println("\n--- Insufficient Balance ---");

        p = poorStudent;

        try {
            p.purchase(pizza, 2);
        } catch (InsufficientBalanceException |
                 InvalidQuantityException |
                 InvalidFoodItemException e) {

            System.out.println("Error: " + e.getMessage());
        }

        // 3. Faculty purchase with 10% discount
        System.out.println("\n--- Faculty Purchase ---");

        p = faculty;

        try {
            p.purchase(sandwich, 2);
        } catch (InsufficientBalanceException |
                 InvalidQuantityException |
                 InvalidFoodItemException e) {

            System.out.println("Error: " + e.getMessage());
        }

        // 4. Invalid quantity
        System.out.println("\n--- Invalid Quantity ---");

        p = student;

        try {
            p.purchase(coffee, 0);
        } catch (InsufficientBalanceException |
                 InvalidQuantityException |
                 InvalidFoodItemException e) {

            System.out.println("Error: " + e.getMessage());
        }

        // 5. Invalid food item - challenge
        System.out.println("\n--- Invalid Food Item ---");

        try {
            p.purchase(null, 1);
        } catch (InsufficientBalanceException |
                 InvalidQuantityException |
                 InvalidFoodItemException e) {

            System.out.println("Error: " + e.getMessage());
        }
    }
}