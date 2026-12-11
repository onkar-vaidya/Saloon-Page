class Employee {
    String name;
    int id;
    double salary;

    Employee(String name, int id, double salary) {
        this.name = name;
        this.id = id;
        this.salary = salary;
    }
}

class Programmer extends Employee {
    double bonus;

    Programmer(String name, int id, double salary, double bonus) {
        super(name, id, salary);
        this.bonus = bonus;
    }

    public static void main(String[] args) {
        Programmer p = new Programmer("Amit", 101, 40000, 8000);
        System.out.println("ID: " + p.id + ", Name: " + p.name);
        System.out.println("Total Salary: " + (p.salary + p.bonus));
    }
}
