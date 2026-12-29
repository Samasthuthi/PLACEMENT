import java.util.*;
class Array{
    static void display(int[] arr){
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }
        System.out.println();

    }
    static void ip(int[] arr,int size){
        Scanner sc=new Scanner(System.in);
        
        System.out.println("Enter the elements of the array");
        for(int i=0;i<size;i++){
            arr[i]=sc.nextInt();
        }
    }
    static void sort(int[] arr){
        for(int i=0;i<arr.length-1;i++){
            for(int j=i+1;j<arr.length;j++){
                if(arr[i]>arr[j]){
                    int temp=arr[i];
                    arr[i]=arr[j];
                    arr[j]=temp;
                }
            }
        }
    }
    static void district(int[] arr){
        for(int i=0;i<arr.length;i++){
            boolean flg=true;
            for(int j=0;j<arr.length;j++){
                if(arr[i]==arr[j] && i!=j){
                    flg=false;
                    break;
                }
            }
            if(flg){
                System.out.print(arr[i]+" ");
            }

        }
    }
    static void copy(int[] arr){
        int arr2[]=new int[arr.length];
        for(int i=0;i<arr.length;i++){
            arr2[i]=arr[i];
        }
        display(arr2);
    }
    static void secondlargest(int[] arr){
        int largest=Integer.MIN_VALUE;
        int secondlargest=Integer.MIN_VALUE;
        for(int i=0;i<arr.length;i++){
            if(arr[i]>largest){
                secondlargest=largest;
                largest=arr[i];
            }
            else if(arr[i]>secondlargest && arr[i]!=largest){
                secondlargest=arr[i];
            }

        }
        System.out.println("Second largest element is:"+secondlargest);
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the size of the array");
        int size=sc.nextInt();
        int arr[]=new int[size];
        ip(arr, size);
        System.out.println("Sorted array is:");
        sort(arr);
        display(arr);
        System.out.println("Distinct elements are:");
        district(arr);
        System.out.println("Copied array is:");
        copy(arr);
        System.out.println("Second largest element is:");
        secondlargest(arr);
    }



}
//HOME WORK

 class Main {

    // 11. Find K Largest Elements
    static void largest(int[] arr, int k) {

        for (int i = 0; i < arr.length; i++) {
            for (int j = i + 1; j < arr.length; j++) {

                if (arr[i] < arr[j]) {
                    int temp = arr[i];
                    arr[i] = arr[j];
                    arr[j] = temp;
                }
            }
        }

        System.out.print("K Largest Elements: ");

        for (int i = 0; i < k && i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }

        System.out.println();
    }


    // 12. Frequency of Each Element
    static void frequency(int[] arr) {

        boolean[] visited = new boolean[arr.length];

        System.out.println("Frequency of Each Element:");

        for (int i = 0; i < arr.length; i++) {

            if (visited[i]) {
                continue;
            }

            int count = 1;

            for (int j = i + 1; j < arr.length; j++) {

                if (arr[i] == arr[j]) {
                    count++;
                    visited[j] = true;
                }
            }

            System.out.println(arr[i] + " : " + count);
        }
    }


    // 13. Separate Even and Odd Numbers
    static void separate(int[] arr) {

        System.out.print("Even Numbers: ");

        for (int i = 0; i < arr.length; i++) {

            if (arr[i] % 2 == 0) {
                System.out.print(arr[i] + " ");
            }
        }

        System.out.println();

        System.out.print("Odd Numbers: ");

        for (int i = 0; i < arr.length; i++) {

            if (arr[i] % 2 != 0) {
                System.out.print(arr[i] + " ");
            }
        }

        System.out.println();
    }


    // 14. Left Rotation
    static void leftRotation(int[] arr, int k) {

        int n = arr.length;
        k = k % n;

        System.out.print("Left Rotation: ");

        for (int i = k; i < n; i++) {
            System.out.print(arr[i] + " ");
        }

        for (int i = 0; i < k; i++) {
            System.out.print(arr[i] + " ");
        }

        System.out.println();
    }


    // 14. Right Rotation
    static void rightRotation(int[] arr, int k) {

        int n = arr.length;
        k = k % n;

        System.out.print("Right Rotation: ");

        for (int i = n - k; i < n; i++) {
            System.out.print(arr[i] + " ");
        }

        for (int i = 0; i < n - k; i++) {
            System.out.print(arr[i] + " ");
        }

        System.out.println();
    }


    // 15. Print Duplicate Numbers
    static void duplicates(int[] arr) {

        System.out.print("Duplicate Numbers: ");

        for (int i = 0; i < arr.length; i++) {

            boolean found = false;

            for (int j = 0; j < i; j++) {

                if (arr[i] == arr[j]) {
                    found = true;
                    break;
                }
            }

            if (!found) {

                for (int j = i + 1; j < arr.length; j++) {

                    if (arr[i] == arr[j]) {
                        System.out.print(arr[i] + " ");
                        break;
                    }
                }
            }
        }

        System.out.println();
    }


    // Main Method
    public static void main(String[] args) {

        int[] arr1 = {3, 8, 6, 5};
        int[] arr2 = {1, 2, 2, 3};
        int[] arr3 = {1, 2, 3, 4};
        int[] arr4 = {1, 2, 3, 4, 5};
        int[] arr5 = {1, 2, 2, 3, 3, 4};

        int k = 2;

        System.out.println("11. K Largest Elements");
        largest(arr1, k);

        System.out.println("\n12. Frequency of Each Element");
        frequency(arr2);

        System.out.println("\n13. Separate Even and Odd");
        separate(arr3);

        System.out.println("\n14. Array Rotation");
        leftRotation(arr4, 2);
        rightRotation(arr4, 2);

        System.out.println("\n15. Print Duplicate Numbers");
        duplicates(arr5);
    }
}
