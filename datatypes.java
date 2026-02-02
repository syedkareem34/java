class datatypes {
    public static void main(String[] args) {
        // Variable declaration and initialization
        // primitive data types
        byte  b = 100;
        short s = 10000;
        int number = 10;
        long longNumber = 100000L;
        float floatNumber = 3.14f;
        double decimalNumber = 5.5;
        char character = 'A';
        String text = "Hello, World!";
        boolean isTrue = true;
        
        // Printing variable values
        System.out.println("Byte: " + b);
        System.out.println("Short: " + s);
        System.out.println("Integer: " + number);
        System.out.println("Long: " + longNumber);
        System.out.println("Float: " + floatNumber);
        System.out.println("Double: " + decimalNumber);
        System.out.println("Character: " + character);
        System.out.println("String: " + text);
        System.out.println("Boolean: " + isTrue);
        // Non Primitive data types

        Integer inteObj = new Integer(50);
        Integer intObj = Integer.valueOf(50);
        Double doubleObj = Double.valueOf(10.5);
        Character charObj = Character.valueOf('B');
        Integer int2Obj = 50;
        int primitiveInt = intObj; //unboxing
        System.out.println("Integer Object: " + intObj);
        System.out.println("Double Object: " + doubleObj);
        System.out.println("Character Object: " + charObj);
        System.out.println(intObj == int2Obj); //true because of integer caching
        System.out.println(intObj == inteObj); //false because different objects
        System.out.println("\n"); //new line
        System.out.println(int2Obj == inteObj); //false because different objects
        System.out.println(primitiveInt);
        System.out.println(primitiveInt == int2Obj); //true because unboxing
    }
}
