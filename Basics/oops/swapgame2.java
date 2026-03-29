public class swapgame2 {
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

        Person p2 = new Person();
        p2.name = "Shyam";
        p2.age = 30;

        p1.sayHi();
        p2.sayHi();
        swap1(p1, p2);
        p1.sayHi();
        p2.sayHi();
    }

    public static void swap1(Person a, Person b) {
        int age = a.age;    // Store the age of a in a temporary variable
        a.age = b.age; // Assign the age of b to a
        b.age = age;        // Assign the age stored in the temporary variable to b
        // Now the ages of a and b are swapped

        String name = a.name; // Store the name of a in a temporary variable
        a.name = b.name;    // Assign the name of b to a
        b.name = name;  // Assign the name stored in the temporary variable to b
        // Now the names of a and b are swapped
        // This swap changes the properties of the objects that a and b reference,
        // so it will affect the original objects p1 and p2 in the main method.
        // function ends here, so a and b go out of scope, but the changes to the properties of the objects they reference will persist.
        
    }
}
