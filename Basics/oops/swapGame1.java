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

    public static void swap1(Person a, Person b) {
        Person temp = a;    // temp references the same object as a
        a = b; //   a now references the same object as b
        b = temp; //    b now references the same object as temp (which is the original object of a)
        // This swap only changes the references a and b point to within this method, 
        // but it does not affect the original references p1 and p2 in the main method.
        // function ends here, so a and b go out of scope and the changes to their references do not affect p1 and p2.
    }
}
