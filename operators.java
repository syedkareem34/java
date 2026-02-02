class operators {
    public static void main(String args[]){
        int x =10 , y = 20;
        // Arithmetic Operators
        System.out.println("x + y = " + (x + y));
        System.out.println("x - y = " + (x - y));
        System.out.println("x * y = " + (x * y));
        System.out.println("x / y = " + (x / y)); //returns quotient
        System.out.println("x % y = " + (x % y)); //returns remainder
        // Relational Operators
        System.out.println("x == y: " + (x == y)); //returns equality
        System.out.println("x != y: " + (x != y)); //returns nonequality
        System.out.println("x > y: " + (x > y));   
        System.out.println("x < y: " + (x < y));
        System.out.println("x >= y: " + (x >= y));
        System.out.println("x <= y: " + (x <= y));
        // Logical Operators
        System.out.println("(x < y) && (x > 5): " + ((x < y) && (x > 5)));
        System.out.println("(x < y) || (x > 15): " + ((x < y) || (x > 15)));
        System.out.println("!(x < y): " + (!(x < y)));
        // Assignment Operators
        int z = x + y;
        System.out.println("z = x + y: " + z);
        z += 5;
        System.out.println("z += 5: " + z);
        z -= 5;
        System.out.println("z -= 5: " + z);
        z *= 2;
        System.out.println("z *= 2: " + z);
        z /= 2;
        System.out.println("z /= 2: " + z);
        z %= 3;
        System.out.println("z %= 3: " + z);
        // Increment and Decrement Operators
        System.out.println("x before increment: " + x);
        System.out.println("x after increment: " + (++x));
        System.out.println("y before decrement: " + y);
        System.out.println("y after decrement: " + (--y));
        //pre and post increment/decrement
        int a = 5;
        System.out.println("a before post-increment: " + a);
        System.out.println("a during post-increment: " + (a++));
        System.out.println("a after post-increment: " + a);
        int b = 5;
        System.out.println("b before pre-increment: " + b);
        System.out.println("b during pre-increment: " + (++b));
        System.out.println("b after pre-increment: " + b);
        // Ternary Operator
        int max = (x > y) ? x : y; 
        System.out.println("Max of x and y: " + max);
        // Bitwise Operators
        System.out.println("x & y: " + (x & y)); // AND meaning bits are both 1
        System.out.println("x | y: " + (x | y)); // OR meaning bits are same
        System.out.println("x ^ y: " + (x ^ y)); // XOR meaning bits are different
        System.out.println("~x: " + (~x));
        System.out.println("x << 2: " + (x << 2)); 
        System.out.println("x >> 2: " + (x >> 2)); 
        // Note: Java does not have a separate unsigned right shift operator for int types
        // as it does for long types (>>>), but it can be used with long values.
        // Example of unsigned right shift with long
        long longX = 10L;
        System.out.println("longX >>> 2: " + (longX >>> 2));
        // End of operators demonstration          
    }
}