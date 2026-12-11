class RectArea {
    int area(int l, int b) {
        return l * b;
    }

    double area(double l, double b) {
        return l * b;
    }

    public static void main(String[] args) {
        RectArea r = new RectArea();
        System.out.println("Int Area: " + r.area(5, 4));
        System.out.println("Double Area: " + r.area(5.5, 4.2));
    }
}
