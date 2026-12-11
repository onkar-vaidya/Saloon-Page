class Box {
    double l, b, h;

    Box() { l = b = h = 1; }
    Box(double side) { l = b = h = side; }
    Box(double l, double b, double h) { this.l = l; this.b = b; this.h = h; }

    double volume() { return l * b * h; }

    public static void main(String[] args) {
        Box b1 = new Box();
        Box b2 = new Box(3);
        Box b3 = new Box(2, 3, 4);
        System.out.println("Default Volume: " + b1.volume());
        System.out.println("Cube Volume: " + b2.volume());
        System.out.println("Cuboid Volume: " + b3.volume());
    }
}
