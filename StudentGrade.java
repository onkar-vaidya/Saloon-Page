import java.util.Scanner;

class StudentGrade {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter percentage: ");
        double p = sc.nextDouble();

        if (p >= 75) System.out.println("Distinction");
        else if (p >= 60) System.out.println("First Class");
        else if (p >= 50) System.out.println("Second Class");
        else if (p >= 40) System.out.println("Pass");
        else System.out.println("Fail");
    }
}
