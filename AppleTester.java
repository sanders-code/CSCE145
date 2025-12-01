// Myya Sanders


public class AppleTester {
    public static void main(String[] args) {
    	Apple a1 = new Apple();
        System.out.println(a1.toString());
        System.out.println("Welcome to the apple tester");

        // Creating a default apple
        Apple defaultApple = new Apple();
        System.out.println("Creating a default apple");
        System.out.println("Printing the default apple's value");
        System.out.println(defaultApple.toString());

        // Creating another apple with valid values
        Apple validApple = new Apple("Granny Smith", 0.75, 0.99);
        System.out.println("\nCreating another apple");
        System.out.println("Setting the new apple's values to valid values");
        System.out.println(validApple.toString());

        // Creating another apple with invalid values
        Apple invalidApple = new Apple("iPad", 2.5, -200);
        System.out.println("\nCreating another default apple");
        System.out.println("Setting the new apple's values to invalid values");
        System.out.println(invalidApple.toString());

        // Checking equality between first and last apple
        System.out.println("\nChecking if the first and last apple have the same values.");
        System.out.println(defaultApple.equals(invalidApple)); // Should be true

        // Demonstrating mutators and accessors
        System.out.println("\nChanging validApple's type to 'Golden Delicious'");
        validApple.setType("Golden Delicious");
        System.out.println("New type: " + validApple.getType());

        System.out.println("Changing validApple's weight to 1.5");
        validApple.setWeight(1.5);
        System.out.println("New weight: " + validApple.getWeight());

        System.out.println("Changing validApple's price to 1.25");
        validApple.setPrice(1.25);
        System.out.println("New price: " + validApple.getPrice());
    }
}
