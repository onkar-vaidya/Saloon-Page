class MultiCatch {
    public static void main(String[] args) {
        try {
            int[] a = {1, 2};
            System.out.println(a[5] / 0);
        } catch (ArithmeticException e) {
            System.out.println("Arithmetic Error");
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Array Index Error");
        } catch (Exception e) {
            System.out.println("General Error");
        } finally {
            System.out.println("Finally block executed");
        }
    }
}
