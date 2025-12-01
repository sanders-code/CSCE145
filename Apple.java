// Myya Sanders

public class Apple {
    // Instance variables (private scope)
    private String type;
    private double weight;
    private double price;

    // Valid apple types
    private static final String[] VALID_TYPES = {
        "Red Delicious", "Golden Delicious", "Gala", "Granny Smith"
    };

    // Default constructor
    public Apple() {
        this.type = "Gala";
        this.weight = 0.0;
        this.price = 0.0;
    }

    // Parameterized constructor
    public Apple(String type, double weight, double price) {
        setType(type);     // Validate and assign type
        setWeight(weight); // Validate and assign weight
        setPrice(price);   // Validate and assign price
    }

    // Accessor for type
    public String getType() {
        return type;
    }

    // Accessor for weight
    public double getWeight() {
        return weight;
    }

    // Accessor for price
    public double getPrice() {
        return price;
    }

    // Mutator for type with validation
    public void setType(String type) {
        for (String valid : VALID_TYPES) {
            if (valid.equals(type)) {
                this.type = type;
                return;
            }
        }
        this.type = "Gala"; // Default if invalid
    }

    // Mutator for weight with validation
    public void setWeight(double weight) {
        if (weight >= 0.0 && weight <= 2.0) {
            this.weight = weight;
        } else {
            this.weight = 0.0; // Default if invalid
        }
    }

    // Mutator for price with validation
    public void setPrice(double price) {
        if (price >= 0.0) {
            this.price = price;
        } else {
            this.price = 0.0; // Default if invalid
        }
    }

    // toString method
    public String toString() {
        return "Type: " + type + " Weight " + weight + " Price " + price;
    }

    // equals method
    public boolean equals(Apple other) {
        return this.type.equals(other.type) &&
               this.weight == other.weight &&
               this.price == other.price;
    }
}
