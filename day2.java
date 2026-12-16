import java.util.Scanner;
class day2{
    static void print(int n){
        for(int i=1;i<=n;i++){
            System.out.print(i+" ");
        }
        System.out.println();
    }
    static void oddeven(int n){
        String odd="";
        String even="";
        for(int i=1;i<=n;i++){
            if(i%2==0){
                even+=i+" ";
            }
            else{
                odd+=i+" ";
            }
        }
        System.out.print("Odd: "+odd);
        System.out.print("Even: "+even);
        System.out.println();
    }
    static void table(int m){
        for(int i=1;i<=10;i++){
            System.out.print(m*i+ " ");
        }
        System.out.println();
    }
    static void sum(int sum){
        int add=0;
        for(int i=1;i<=sum;i++){
            add+=i;
        }
        System.out.println(add);
    }
    static void factorial(int n){
        int fact=1;
        for(int i=1;i<=n;i++){
            fact*=i;
        }
        System.out.println(fact);
    }
    static void sumfactorial(int n){
        Scanner sc =new Scanner(System.in);
        int add=0;
        for(int i=0;i<n;i++){
            int num=sc.nextInt();
            int fact=1;
            for(int j=1;j<=num;j++){
                fact*=j;
                
            }
            add+=fact;
        }
        System.out.println(add);
    }
    static void sumoddeven(int n){
        int oddsum=0;
        int evensum=0;
        for(int i=1;i<=n;i++){
            if(i%2==0){
                evensum+=i;
            }
            else{
                oddsum+=i;
            }
        }
        System.out.println("Sum of odd numbers: " + oddsum);
        System.out.println("Sum of even numbers: " + evensum);
    }
    static void prime(int n){
        int count=0;
        if(n<=1){
            System.out.println("Not Prime");
            return;
        }
        for(int i=1;i<=n;i++){
            if(n%i==0){
                count++;
            }
        }
        if(count==2){
            System.out.println("Prime");
        }
        else{
            System.out.println("Not Prime");
        }
    }
    static void fabanocci(int n){
        int a=0;
        int b=1;
        System.out.print(a+" "+b+" ");
        for(int i=2;i<n;i++){
            int c=a+b;
            System.out.print(c+" ");
            a=b;
            b=c;
        }
        System.out.println();
    }

    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.err.println("Enter the value of n");
        int n=sc.nextInt();
        print(n);
        oddeven(n);
        System.out.println("Enter the table value");
        int m=sc.nextInt();
        table(m);
        System.out.println("Enter the sum value");
        int s=sc.nextInt();   
        sum(s);
        System.out.println("Enter the factorial value");
        int f=sc.nextInt(); 
        factorial(f);
        System.out.println("Enter the sum of factorial value");
        int sf=sc.nextInt();    
        sumfactorial(sf);
        System.out.println("Enter the prime value");
        int p=sc.nextInt();
        prime(p);
        System.out.println("Enter the Fibonacci value");    
        int fib=sc.nextInt();
        fabanocci(fib);
    }
}
class day22{
    static void reversedigit(int digit){
        int rev=0;
        while(digit!=0){
            int rem=digit%10;
            rev=rev*10+rem;

            digit/=10;
            
        }
        System.out.print(rev+" ");
    }
    static void dectobin(int n){
        String bin="";
        while(n!=0){
            int rem =n%2;
            int q=n/2;
            bin=rem+bin;
            n=q;
        }
        System.out.print(bin);
    }
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the digit");
        int digit=sc.nextInt();
        reversedigit(digit);
        System.out.println("Enter the decimal number");
        int n=sc.nextInt();
        dectobin(n);
    }
}