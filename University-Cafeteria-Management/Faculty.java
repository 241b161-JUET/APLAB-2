public class Faculty extends Person {

    public Faculty(String name, double balance) {
        super(name, balance);
    }

    @Override
    public void purchase(FoodItem item, int quantity)
            throws InsufficientBalanceException,
                   InvalidQuantityException,
                   InvalidFoodItemException {

        if (item == null) {
            throw new InvalidFoodItemException("Food item cannot be null.");
        }

        if (quantity <= 0) {
            throw new InvalidQuantityException(
                    "Quantity must be greater than 0."
            );
        }

        double normalBill = item.getPrice() * quantity;
        double discountedBill = normalBill * 0.90;

        if (balance < discountedBill) {
            throw new InsufficientBalanceException(
                    "Insufficient balance. Required: ₹" +
                    discountedBill + ", Available: ₹" + balance
            );
        }

        balance -= discountedBill;

        System.out.println("Faculty: " + name);
        System.out.println("Purchased: " + quantity + " "
                + item.getName());
        System.out.println("Normal bill: ₹" + normalBill);
        System.out.println("10% Faculty discount: ₹"
                + (normalBill * 0.10));
        System.out.println("Final bill: ₹" + discountedBill);
        System.out.println("Remaining balance: ₹" + balance);
    }
}