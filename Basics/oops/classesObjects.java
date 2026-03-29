
public class classesObjects {
    public static class Person {
        int age;
        String name;

        void sayHi() {
            System.out.println("Hi, I am " + name + " and I am " + age + " years old.");
        }
    }
    public static void main(String[] args) {
        Person p1 = new Person();
        p1.name = "Ram";
        p1.age = 25;
        p1.sayHi();

        Person p2 = new Person();
        p2.name = "90";
        p2.age = 30;
        p2.sayHi();
    }
}
