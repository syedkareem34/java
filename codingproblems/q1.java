
import java.util.Scanner;
class q1 {
    public static void main(String args[]){
        /* Write a program to take input from user to enter size of array and
            * elements in array and print the elements of the array.
        */
       Scanner sc = new Scanner(System.in);
       System.out.println("Enter the size of array:");
       int size = sc.nextInt();
       int arr[] = new int[size];
       for(int i=0; i<size; i++){
              System.out.println("Enter element "+(i+1) + ":");
              arr[i] = sc.nextInt();            
       }
       for(int i=0;i<size;i++){
        System.out.print(arr[i]);
        if(i!=size-1){
            System.out.print(", ");
        }
       }
       System.out.println(" ");
        int arr2[] = new int[5];
        for(int i=0;i<5;i++){
            System.out.println("Enter element "+(i+1) + ":");
            arr2[i]=sc.nextInt();
            System.out.println("elements" + arr2[i]);
        }
        sc.close();
    }
}