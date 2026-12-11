class Person {
    String name;
    int age;

    Person() {
        name = "John";
        age = 20;
    }

    public static void main(String[] args) {
        Person p = new Person();
        System.out.println("Name: " + p.name);
        System.out.println("Age: " + p.age);
    }
}
