import java.util.Scanner;
class array_2d{
    static void ip(int arr[][],int row,int col){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the elements of the array");
        for(int i=0;i<row;i++){
            for(int j=0;j<col;j++){
                arr[i][j]=sc.nextInt();
            }
        }
    }
    static void sum(int arr[][],int row,int col){
        int sum=0;
        for(int  i=0;i<row;i++){
            for(int j=0;j<col;j++){
                sum+=arr[i][j];
            }
        }
        System.out.println("Sum of matrix:"+sum);
    }
    static void product(int arr[][],int row,int col){
        long product=1;
        for(int  i=0;i<row;i++){
            for(int j=0;j<col;j++){
                product*=arr[i][j];
            }
        }
        System.out.println("product of matrix:"+ product);
    }
    static boolean search(int arr[][],int row,int col,int key){
        for(int i=0;i<row;i++){
            for(int j=0;j<col;j++){
                if(arr[i][j]==key){
                    return true;
                }
            }
        }
        return false;
    }
    static void sumrow(int arr[][],int row,int col){
        for(int i=0;i<row;i++){
            int sum=0;
            for(int j=0;j<col;j++){
                sum+=arr[i][j];
            }
            System.out.println("Sum of "+i+"th row:"+sum);
        }
        
    }
    static void sumcol(int arr[][],int row,int col){
        for(int i=0;i<col;i++){
            int sum=0;
            for(int j=0;j<row;j++){
                sum+=arr[j][i];
            }
            System.out.println("Sum of "+i+"th column:"+sum);
        }
        
    }
    static void productrow(int arr[][],int row, int col){
        for(int i=0;i<row;i++){
            long product=1;
            for(int j=0;j<col;j++){
                product*=arr[i][j];
            }
            System.out.println("Product of "+i+"th row:"+product);
        }
    }
    static void productcol(int arr[][],int row, int col){
        for(int i=0;i<col;i++){
            long product=1;
            for(int j=0;j<row;j++){
                product*=arr[j][i];
            }
            System.out.println("Product of "+i+"th column:"+product);
        }
    }

    static void display(int[][] arr){
        for(int i=0;i<arr.length;i++){
            for(int j=0;j<arr[i].length;j++){
                System.out.print(arr[i][j]+" ");
            }
            System.out.println();
        }
        
    }
    static void primarydiagonal(int arr[][],int row,int col){
        System.out.println("Primary Diagonal:");
        for(int i=0;i<row;i++){
            System.out.println(arr[i][i]);
        }
    }
     static void primarydiagonalsum(int arr[][],int row,int col){
        int sum=0;
        
        for(int i=0;i<row;i++){
            sum+=arr[i][i];
        }
        System.out.println("Primary Diagonal sum:" +sum);
    }
     static void primarydiagonalproduct(int arr[][],int row,int col){
        long product=1;
        for(int i=0;i<row;i++){
            product*=arr[i][i];
        }
        System.out.println("Primary Diagonal product:"+product);
    }
    static void secondarydiagonal(int arr[][],int row,int col){
        System.out.println("Secondary diagonal:");
        for(int i=0;i<row;i++){
            System.out.println(arr[i][col-i-1]);
        }
    }
    static void secondarydiagonalsum(int arr[][],int row,int col){
        int sum=0;
        
        for(int i=0;i<row;i++){
            sum+=arr[i][col-i-1];
        }
        System.out.println("Secondary diagonal sum:"+sum);
    }
    static void secondarydiagonalproduct(int arr[][],int row,int col){
        long product=1;
        
        for(int i=0;i<row;i++){
            product*=arr[i][col-i-1];
        }
        System.out.println("Secondary diagonal product:"+product);
    }
    static void largest(int arr[][],int row,int col){
        int largest=Integer.MIN_VALUE;
        for(int i=0;i<row;i++){
            for(int j=0;j<col;j++){
                if(arr[i][j]>largest){
                    largest=arr[i][j];
                }
            }
        }
        System.out.println("Largest element:"+largest);
    }
    static void secondlargest(int arr[][],int row,int col){
        int first=Integer.MIN_VALUE;
        int second=Integer.MIN_VALUE;
        for(int i=0;i<row;i++){
            for(int j=0;j<col;j++){
                if(arr[i][j]>first){
                    second=first;
                    first=arr[i][j];
                }
                else if(arr[i][j]>second && arr[i][j]!=first){
                    second=arr[i][j];
                }
            }
        }
        System.out.println("Second largest element:"+second);
    }
    static void transpose(int arr[][],int row ,int col){
        int trans[][]=new int[col][row];
        System.out.println("Original matrix:");
        display(arr);
        for(int i=0;i<row;i++){
            for(int j=0;j<col;j++){
                trans[j][i]=arr[i][j];
            }
        }
        System.out.println("Transpose of the matrix:");
        display(trans);
    }


    
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter the row:");
        int row=sc.nextInt();
        System.out.print("Enter the column:");
        int col=sc.nextInt();
        int[][] arr=new int[row][col];
        ip(arr,row,col);
        display(arr);
        sum(arr,row,col);
        product(arr,row,col);
        System.out.print("Enter the key value tosearch:");
        int key=sc.nextInt();
        System.out.println(search(arr,row,col,key));
        sumrow(arr,row,col);
        sumcol(arr,row,col);
        productrow(arr,row,col);
        productcol(arr,row,col);
        primarydiagonal(arr,row,col);
        primarydiagonalsum(arr,row,col);
        primarydiagonalproduct(arr,row,col);
        secondarydiagonal(arr,row,col);
        secondarydiagonalsum(arr,row,col);
        secondarydiagonalproduct(arr,row,col);
        largest(arr,row,col);
        secondlargest(arr,row,col);
        transpose(arr,row,col);
    }
}


//HOME WORK


class MatrixOperations {

    static Scanner sc = new Scanner(System.in);

    // 1. Matrix Multiplication
    static void multiplication() {
        System.out.print("Enter rows and columns of A: ");
        int r1 = sc.nextInt();
        int c1 = sc.nextInt();

        System.out.print("Enter rows and columns of B: ");
        int r2 = sc.nextInt();
        int c2 = sc.nextInt();

        if (c1 != r2) {
            System.out.println("Multiplication not possible");
            return;
        }

        int[][] a = new int[r1][c1];
        int[][] b = new int[r2][c2];
        int[][] result = new int[r1][c2];

        System.out.println("Enter Matrix A:");
        for (int i = 0; i < r1; i++)
            for (int j = 0; j < c1; j++)
                a[i][j] = sc.nextInt();

        System.out.println("Enter Matrix B:");
        for (int i = 0; i < r2; i++)
            for (int j = 0; j < c2; j++)
                b[i][j] = sc.nextInt();

        for (int i = 0; i < r1; i++) {
            for (int j = 0; j < c2; j++) {
                for (int k = 0; k < c1; k++) {
                    result[i][j] += a[i][k] * b[k][j];
                }
            }
        }

        System.out.println("Result:");
        for (int i = 0; i < r1; i++) {
            for (int j = 0; j < c2; j++)
                System.out.print(result[i][j] + " ");
            System.out.println();
        }
    }

    // 2. Check Whether Two Matrices Are Equal
    static void equalMatrix() {
        System.out.print("Enter rows and columns: ");
        int r = sc.nextInt();
        int c = sc.nextInt();

        int[][] a = new int[r][c];
        int[][] b = new int[r][c];

        System.out.println("Enter Matrix A:");
        for (int i = 0; i < r; i++)
            for (int j = 0; j < c; j++)
                a[i][j] = sc.nextInt();

        System.out.println("Enter Matrix B:");
        for (int i = 0; i < r; i++)
            for (int j = 0; j < c; j++)
                b[i][j] = sc.nextInt();

        boolean equal = true;

        for (int i = 0; i < r; i++) {
            for (int j = 0; j < c; j++) {
                if (a[i][j] != b[i][j])
                    equal = false;
            }
        }

        if (equal)
            System.out.println("Matrices are Equal");
        else
            System.out.println("Matrices are Not Equal");
    }

    // 3. Inverse of a 2x2 Matrix
    static void inverseMatrix() {
        int[][] a = new int[2][2];

        System.out.println("Enter 2x2 Matrix:");
        for (int i = 0; i < 2; i++)
            for (int j = 0; j < 2; j++)
                a[i][j] = sc.nextInt();

        int det = a[0][0] * a[1][1] -
                  a[0][1] * a[1][0];

        if (det == 0) {
            System.out.println("Inverse does not exist");
            return;
        }

        System.out.println("Inverse Matrix:");

        System.out.println((double) a[1][1] / det + " " +
                           (double) -a[0][1] / det);

        System.out.println((double) -a[1][0] / det + " " +
                           (double) a[0][0] / det);
    }

    // 4. Check Sparse Matrix
    static void sparseMatrix() {
        System.out.print("Enter rows and columns: ");
        int r = sc.nextInt();
        int c = sc.nextInt();

        int[][] a = new int[r][c];
        int zero = 0;

        System.out.println("Enter Matrix:");
        for (int i = 0; i < r; i++) {
            for (int j = 0; j < c; j++) {
                a[i][j] = sc.nextInt();

                if (a[i][j] == 0)
                    zero++;
            }
        }

        if (zero > (r * c) / 2)
            System.out.println("Sparse Matrix");
        else
            System.out.println("Not a Sparse Matrix");
    }

    // 5. Adjacency Matrix for Graph
    static void adjacencyMatrix() {
        System.out.print("Enter number of vertices: ");
        int n = sc.nextInt();

        int[][] a = new int[n][n];

        System.out.print("Enter number of edges: ");
        int e = sc.nextInt();

        System.out.println("Enter edges (u v), vertices from 0 to " + (n - 1) + ":");

        for (int i = 0; i < e; i++) {
            int u = sc.nextInt();
            int v = sc.nextInt();

            a[u][v] = 1;
            a[v][u] = 1; // Undirected graph
        }

        System.out.println("Adjacency Matrix:");

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++)
                System.out.print(a[i][j] + " ");
            System.out.println();
        }
    }

    // 6. Interchange Rows and Columns (Transpose)
    static void interchange() {
        System.out.print("Enter rows and columns: ");
        int r = sc.nextInt();
        int c = sc.nextInt();

        int[][] a = new int[r][c];

        System.out.println("Enter Matrix:");
        for (int i = 0; i < r; i++)
            for (int j = 0; j < c; j++)
                a[i][j] = sc.nextInt();

        System.out.println("After Interchanging Rows and Columns:");

        for (int j = 0; j < c; j++) {
            for (int i = 0; i < r; i++)
                System.out.print(a[i][j] + " ");
            System.out.println();
        }
    }

    public static void main(String[] args) {

        System.out.println("1. Matrix Multiplication");
        System.out.println("2. Equal Matrix");
        System.out.println("3. Inverse Matrix");
        System.out.println("4. Sparse Matrix");
        System.out.println("5. Adjacency Matrix");
        System.out.println("6. Interchange Rows and Columns");

        System.out.print("Enter your choice: ");
        int choice = sc.nextInt();

        switch (choice) {
            case 1: multiplication(); break;
            case 2: equalMatrix(); break;
            case 3: inverseMatrix(); break;
            case 4: sparseMatrix(); break;
            case 5: adjacencyMatrix(); break;
            case 6: interchange(); break;
            default: System.out.println("Invalid Choice");
        }
    }
}
