
class q2{
    public static void main(String args[]){
        // second highest of an array
       /* int arr[] = {20, 10, 4, 45, 99};
        for(int i=0;i<arr.length;i++){
            for(int j=i+1;j<arr.length;j++){
                if(arr[i]>arr[j]){
                    int temp = arr[i];
                    arr[i] =arr[j];
                    arr[j] = temp;
                }
            }
        }
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i] + " ");
        }
        System.out.println(" ");
        System.out.println("Second highest element is: " + arr[arr.length-2]);   */

        int arr[] = {20, 10, 4, 45, 99, 99, 45};
        System.out.println(Secondhighest(arr));
    }
    static int Secondhighest(int []arr){
        for(int i=0;i<arr.length;i++){
            for(int j=i+1;j<arr.length;j++){
                if(arr[i]>arr[j]){
                    int temp = arr[i];
                    arr[i] =arr[j];
                    arr[j] = temp;
                }
            }
        }
        return arr[arr.length-2];
    }
}