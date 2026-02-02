class Arrays {
    public static void main(String args[]){
        /*
        //Declaring arrays
        int arr[];
        //initializing
        arr = new int[5];
        //assigning values
        arr[0] = 10;
        arr[1] = 20;
        arr[2] = 30;
        arr[3] = 40;
        arr[4] = 50;
        //printing values
        System.out.println("Array elements:");
        for(int i = 0; i < arr.length; i++){
            System.out.println("Element at index " + i + ": " + arr[i]);
        }
        */

        // Single Dimensional Array
        int[] singleArray = {10, 20, 30, 40, 50};
        System.out.println("Single Dimensional Array:");
        for(int i = 0; i < singleArray.length; i++){
            System.out.println("Element at index " + i + ": " + singleArray[i]);
        }


        // taking input for array
        java.util.Scanner scanner = new java.util.Scanner(System.in);
        System.out.println("\nEnter 5 integers for the array:");
        int[] inputArray = new int[5];
        for(int i = 0; i < inputArray.length; i++){
            System.out.print("Element " + (i + 1) + ": ");
            inputArray[i] = scanner.nextInt();
        }
        System.out.println("\nYou entered:");
        for(int i = 0; i < inputArray.length; i++){
            System.out.println("Element at index " + i + ": " + inputArray[i]);
        }   


        // Multi Dimensional Array
        int[][] multiArray = {
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9}
        };
        System.out.println("\nMulti Dimensional Array:");
        for(int i = 0; i < multiArray.length; i++){
            for(int j = 0; j < multiArray[i].length; j++){
                System.out.print(multiArray[i][j] + " ");
            }
            System.out.println();
        }

        
        // taking input for multi dimensional array
        System.out.println("\nEnter elements for a 2x2 matrix:");
        int[][] inputMultiArray = new int[2][2];
        for(int i = 0; i < 2; i++){
            for(int j = 0; j < 2; j++){
                System.out.print("Element at (" + i + "," + j + "): ");
                inputMultiArray[i][j] = scanner.nextInt();
            }
        }
        System.out.println("\nYou entered the following matrix:");
        for(int i = 0; i < 2; i++){
            for(int j = 0; j < 2; j++){
                System.out.print(inputMultiArray[i][j] + " ");
            }
            System.out.println();
        }
        scanner.close();
    }
}