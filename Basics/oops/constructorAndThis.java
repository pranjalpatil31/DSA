public class constructorAndThis {

    // Steps =
        //1. Space is allocated in heap memory for the object.
        //2. Parsing of constructor is done
        //3. Constructor Firing happens and the object is initialized with default values (0 for int, null for String, etc.) if we do not provide any values.
        //4. Reference variable is assigned the address of the object in heap memory.
        //5. Object is ready to use.

        // If you provide parameterized constructor, then you will not get default constructor. 
        // If you want to have both default and parameterized constructor, then you need to define both of them in the class.
    
    public static class Person {
        int age;
        String name;

        void sayHi() {
            System.out.println("Hi, I am " + name + " and I am " + age + " years old.");
        }

        Person() {
            // This is a constructor. It is called when we create an object of the class. It is used to initialize the object.
            // default constructor is provided by java compiler if we do not define any constructor in the class.
            // It has the same name as the class and does not have a return type.
            // We can also have parameterized constructors to initialize the object with specific values.
            // when we create an object of the class, the constructor is called automatically and it initializes the object with default values (0 for int, null for String, etc.) if we do not provide any values.


        }

        Person(String name, int age) {
            // This is a parameterized constructor. It is used to initialize the object with specific values.
            // this keyword is used to refer to the current object. 
            // It is used to differentiate between instance variables and local variables when they have the same name.
            // this passes automatically into stack when we call the constructor. It is used to access the instance variables of the current object.
            
            this.name = name; 
            this.age = age;
        }
    }

    public static void main(String[] args) {
        Person p1 = new Person(); // Using default constructor to initialize the object
        p1.name = "Ram";
        p1.age = 25;
        p1.sayHi();

        Person p2 = new Person("Shyam", 30); // Using parameterized constructor to initialize the object
        p2.sayHi();
    }

}
