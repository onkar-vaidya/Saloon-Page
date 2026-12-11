class PersonBase {
    String name = "Rahul";
}

class EmpMid extends PersonBase {
    int id = 101;
}

class Manager extends EmpMid {
    String dept = "IT";

    public static void main(String[] args) {
        Manager m = new Manager();
        System.out.println("Name: " + m.name);
        System.out.println("ID: " + m.id);
        System.out.println("Dept: " + m.dept);
    }
}
