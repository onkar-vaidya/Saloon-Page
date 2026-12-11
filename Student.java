import java.util.Scanner;

class Student {
    int rollNo;
    String name;
    int[] marks = new int[3];

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Student s = new Student();
        System.out.print("Enter Roll No and Name: ");
        s.rollNo = sc.nextInt();
        s.name = sc.next();

        int total = 0;
        System.out.print("Enter 3 subject marks: ");
        for (int i = 0; i < 3; i++) {
            s.marks[i] = sc.nextInt();
            total += s.marks[i];
        }
        System.out.println("Total: " + total);
        System.out.println("Percentage: " + (total / 3.0));
    }
}
