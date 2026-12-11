class Car {
    String brand, model;
    double price;

    void display() {
        System.out.println("Brand: " + brand);
        System.out.println("Model: " + model);
        System.out.println("Price: " + price);
    }

    public static void main(String[] args) {
        Car c = new Car();
        c.brand = "Hyundai";
        c.model = "Aura";
        c.price = 850000;
        c.display();
    }
}
