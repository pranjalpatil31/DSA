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

        // You are swapping the data inside objects, not the references(objets).
        int age = a.age;    // age = 25
        a.age = b.age;     // Ram → 30
        b.age = age;         // Shyam → 25
        // Now the ages of a and b are swapped

        String name = a.name; // "Ram"
        a.name = b.name;    // Ram → Shyam
        b.name = name;  // Shyam → Ram
        // Now the names of a and b are swapped
        // Swapping works here because we modify object properties, not references. 
        // Since both references point to the same objects, changes reflect outside the method.

        //changes in heap memory, so changes are reflected outside the method.
    }
}
