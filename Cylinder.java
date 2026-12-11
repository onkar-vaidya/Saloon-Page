interface Operation {
    double area();
    double volume();
}

class Cylinder implements Operation {
    double r, h;

    Cylinder(double r, double h) {
        this.r = r;
        this.h = h;
    }

    public double area() {
        return 2 * 3.14 * r * (r + h);
    }

    public double volume() {
        return 3.14 * r * r * h;
    }

    public static void main(String[] args) {
        Cylinder c = new Cylinder(3, 5);
        System.out.println("Area: " + c.area());
        System.out.println("Volume: " + c.volume());
    }
}
