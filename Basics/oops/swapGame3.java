public class swapGame3 {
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
        a = new Person();   // a → (new object: age=0, name=null)

        int age = a.age;    // age = 0 (default value for int in new object)
        // a → (0, null)
        // b → (Shyam, 30)   ← still pointing to p2
        a.age = b.age;     // a's age = 30, but this does not affect p1 or p2
        b.age = age;       // b's age = 0, this will affct p2's age not p1 because b is still referencing p2
        b = new Person();   // b → (new object: 0, null)


        String name = a.name; // b → (new object: 0, null)
        a.name = b.name;    // a's name is set to null, but this does not affect p1 or p2
        b.name = name;  // b's name is set to null, but this does not affect p1 or p2

        //p1 → (Ram, 25)   ✅ unchanged
        //p2 → (Shyam, 0)  ⚠ only age changed earlier
    }
}
