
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

        Person p3 = p1; // p3 references the same object as p1
        p3.name = "Shyam"; // This will change the name for both p1 and p3
        p3.age = 20; // This will change the age for both p1 and p3
        p1.sayHi(); // This will print "Hi, I am Shyam and I am 20 years old."
    }
}
