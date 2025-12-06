public class DataTypesExample {

    public static void main(String[] args) {

        // ----- Primitive Data Types -----

        byte byteValue = 10; // 1 byte, range: -128 to 127
        short shortValue = 200; // 2 bytes
        int intValue = 50000; // 4 bytes
        long longValue = 10000000000L; // 8 bytes (L is mandatory)

        float floatValue = 12.34f; // 4 bytes (f is mandatory)
        double doubleValue = 12345.6789; // 8 bytes

        char charValue = 'A'; // 2 bytes, stores a single character
        boolean isJavaEasy = true; // 1 bit (true/false)

        // ----- Non-Primitive Data Types -----

        String name = "Akshay"; // String object
        int[] marks = { 85, 90, 95 }; // Array
        Integer age = 22; // Wrapper class
        StringBuilder message = new StringBuilder("Java "); // Class / object
        message.append("Programming");

        // ----- Output -----

        System.out.println("byte: " + byteValue);
        System.out.println("short: " + shortValue);
        System.out.println("int: " + intValue);
        System.out.println("long: " + longValue);

        System.out.println("float: " + floatValue);
        System.out.println("double: " + doubleValue);

        System.out.println("char: " + charValue);
        System.out.println("boolean: " + isJavaEasy);

        System.out.println("String: " + name);
        System.out.println("Array element: " + marks[1]);
        System.out.println("Wrapper class: " + age);
        System.out.println("Object (StringBuilder): " + message);
    }
}
