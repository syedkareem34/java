class controlStatements {
    public static void main(String args[]){
        int number = 10;
        // If-Else Statement
        if(number > 0){ 
            System.out.println("The number is positive.");
        } else if(number < 0){
            System.out.println("The number is negative.");
        } else {
            System.out.println("The number is zero.");
        }           
        // Switch Statement
        int day = 3;
        switch(day){
            case 1 -> System.out.println("Monday");
            case 2 -> System.out.println("Tuesday");
            case 3 -> System.out.println("Wednesday");
            case 4 -> System.out.println("Thursday");
            case 5 -> System.out.println("Friday");
            case 6 -> System.out.println("Saturday");
            case 7 -> System.out.println("Sunday");
            default -> System.out.println("Invalid day");
        }
        // For Loop
        for(int i = 1; i <= 5; i++){
            System.out.println("For Loop iteration: " + i);
        }
        //types of for loops
        // Enhanced For Loop
        int[] numbers = {1, 2, 3, 4, 5};
        for(int num : numbers){
            System.out.println("Enhanced For Loop number: " + num);
        }   
        // Nested For Loop
        for(int i = 1; i <= 3; i++){
            for(int j = 1; j <= 2; j++){
                System.out.println("Nested For Loop i: " + i + ", j: " + j);
            }
        }
        // While Loop
        int count = 1;
        while(count <= 5){
            System.out.println("While Loop iteration: " + count);
            count++;
        }
        // Do-While Loop
        int cnt = 6;
        do{
            System.out.println("Do-While Loop iteration: " + cnt);
            cnt++;
        } while(cnt <= 5);

    }
}