public class swapGame1 {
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

    // Java does NOT pass objects directly.
    // It passes a copy of the reference (address).

    public static void swap1(Person a, Person b) {
        Person temp = a; // temp → Ram
        a = b;          // a → Shyam
        b = temp;       // b → Ram
        // Only a and b are swapped, NOT p1 and p2. 
        // Original p1 and p2 are untouched because a and b are just copies of the references to the original objects.
        // After function ends, a and b are destroyed.

        // Java uses pass-by-value, so object references are copied. 
        // Swapping inside method only swaps local copies, not original objects.
    }
}
