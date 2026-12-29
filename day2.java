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


//HOME WORK

import java.util.*;

class NumberProblems {

    // 1. Print digits in reverse order
    static void printReverseOrder(int n) {
        while (n > 0) {
            int rem = n % 10;
            System.out.print(rem + " ");
            n /= 10;
        }
        System.out.println();
    }

    // 2. Count number of digits
    static int countDigits(int n) {
        int count = 0;
        if (n == 0) return 1;

        while (n > 0) {
            count++;
            n /= 10;
        }
        return count;
    }

    // 3. Sum of all digits
    static int sumDigits(int n) {
        int sum = 0;
        while (n > 0) {
            sum += n % 10;
            n /= 10;
        }
        return sum;
    }

    // 4. Product of all digits
    static int productDigits(int n) {
        int product = 1;
        if (n == 0) return 0;

        while (n > 0) {
            product *= n % 10;
            n /= 10;
        }
        return product;
    }

    // 5. Sum of factorial of each digit
    static int sumFactorialDigits(int n) {
        int sum = 0;

        while (n > 0) {
            int rem = n % 10;
            int fact = 1;

            for (int i = 1; i <= rem; i++) {
                fact *= i;
            }

            sum += fact;
            n /= 10;
        }
        return sum;
    }

    // 6. Reverse the number
    static int reverseNumber(int n) {
        int rev = 0;

        while (n > 0) {
            int rem = n % 10;
            rev = rev * 10 + rem;
            n /= 10;
        }
        return rev;
    }

    // 7. Count odd and even digits
    static void countOddEvenDigits(int n) {
        int odd = 0, even = 0;

        while (n > 0) {
            int rem = n % 10;

            if (rem % 2 == 0)
                even++;
            else
                odd++;

            n /= 10;
        }

        System.out.println("Odd = " + odd);
        System.out.println("Even = " + even);
    }

    // 8. Identify prime digits
    static void primeDigits(int n) {
        System.out.print("Prime digits: ");

        while (n > 0) {
            int rem = n % 10;

            if (rem == 2 || rem == 3 ||
                rem == 5 || rem == 7) {
                System.out.print(rem + " ");
            }

            n /= 10;
        }
        System.out.println();
    }

    // 9. Palindrome Number
    static void palindrome(int n) {
        int original = n;
        int rev = 0;

        while (n > 0) {
            int rem = n % 10;
            rev = rev * 10 + rem;
            n /= 10;
        }

        if (original == rev)
            System.out.println("Palindrome");
        else
            System.out.println("Not Palindrome");
    }

    // 10. Armstrong Number
    static void armstrong(int n) {
        int original = n;
        int temp = n;
        int count = 0;
        long sum = 0;

        do {
            count++;
            temp /= 10;
        } while (temp > 0);

        temp = n;

        while (temp > 0) {
            int rem = temp % 10;
            long power = 1;

            for (int i = 1; i <= count; i++) {
                power *= rem;
            }

            sum += power;
            temp /= 10;
        }

        if (sum == original)
            System.out.println("Armstrong Number");
        else
            System.out.println("Not Armstrong Number");
    }

    // 11. Adam Number
    static void adamNumber(int n) {
        int rev = 0;
        int temp = n;

        while (temp > 0) {
            rev = rev * 10 + temp % 10;
            temp /= 10;
        }

        long square1 = (long) n * n;
        long square2 = (long) rev * rev;

        long reverseSquare1 = 0;
        temp = (int) square1;

        while (temp > 0) {
            reverseSquare1 = reverseSquare1 * 10 + temp % 10;
            temp /= 10;
        }

        if (reverseSquare1 == square2)
            System.out.println("Adam Number");
        else
            System.out.println("Not Adam Number");
    }

    // 12. Kaprekar Number
    static void kaprekarNumber(int n) {
        long square = (long) n * n;
        long temp = n;
        long divisor = 1;

        while (temp > 0) {
            divisor *= 10;
            temp /= 10;
        }

        long right = square % divisor;
        long left = square / divisor;

        if (left + right == n)
            System.out.println("Kaprekar Number");
        else
            System.out.println("Not Kaprekar Number");
    }

    // 13. Happy Number
    static void happyNumber(int n) {
        int temp = n;

        while (temp != 1 && temp != 4) {
            int sum = 0;

            while (temp > 0) {
                int rem = temp % 10;
                sum += rem * rem;
                temp /= 10;
            }

            temp = sum;
        }

        if (temp == 1)
            System.out.println("Happy Number");
        else
            System.out.println("Not Happy Number");
    }

    // 14. Strong Number
    static void strongNumber(int n) {
        int original = n;
        int sum = 0;

        while (n > 0) {
            int rem = n % 10;
            int fact = 1;

            for (int i = 1; i <= rem; i++) {
                fact *= i;
            }

            sum += fact;
            n /= 10;
        }

        if (sum == original)
            System.out.println("Strong Number");
        else
            System.out.println("Not Strong Number");
    }

    // 15. Lucas Number Series
    static void lucasSeries(int n) {
        int a = 2, b = 1;

        for (int i = 1; i <= n; i++) {
            System.out.print(a + " ");

            int c = a + b;
            a = b;
            b = c;
        }

        System.out.println();
    }

    // 16. Harshad Number
    static void harshadNumber(int n) {
        int temp = n;
        int sum = 0;

        while (temp > 0) {
            sum += temp % 10;
            temp /= 10;
        }

        if (sum != 0 && n % sum == 0)
            System.out.println("Harshad Number");
        else
            System.out.println("Not Harshad Number");
    }

    // 17. Print digits with space (original order)
    static void printDigitsSpace(int n) {
        String str = String.valueOf(n);

        for (int i = 0; i < str.length(); i++) {
            System.out.print(str.charAt(i) + " ");
        }

        System.out.println();
    }

    // 18. Print all even and odd digits
    static void printEvenOddDigits(int n) {
        String str = String.valueOf(n);
        String even = "";
        String odd = "";

        for (int i = 0; i < str.length(); i++) {
            int digit = str.charAt(i) - '0';

            if (digit % 2 == 0)
                even += digit + " ";
            else
                odd += digit + " ";
        }

        System.out.println("Even: " + even);
        System.out.println("Odd: " + odd);
    }

    // 19. Disarium Number
    static void disariumNumber(int n) {
        int original = n;
        int temp = n;
        int count = 0;
        long sum = 0;

        do {
            count++;
            temp /= 10;
        } while (temp > 0);

        temp = n;

        while (temp > 0) {
            int rem = temp % 10;
            long power = 1;

            for (int i = 1; i <= count; i++) {
                power *= rem;
            }

            sum += power;
            count--;
            temp /= 10;
        }

        if (sum == original)
            System.out.println("Disarium Number");
        else
            System.out.println("Not Disarium Number");
    }

    // 20. Merge two numbers
    static String mergeNumbers(int a, int b) {
        return String.valueOf(a) + String.valueOf(b);
    }

    // 21. Split Phone Number
    static void splitPhoneNumber(String phone) {
        if (phone.length() != 10) {
            System.out.println("Invalid phone number");
            return;
        }

        System.out.println(
            phone.substring(0, 3) + "-" +
            phone.substring(3, 6) + "-" +
            phone.substring(6, 10)
        );
    }

    // 22. Convert Integer to Binary
    static String integerToBinary(int n) {
        if (n == 0) return "0";

        String binary = "";

        while (n > 0) {
            int rem = n % 2;
            binary = rem + binary;
            n /= 2;
        }

        return binary;
    }

    public static void main(String[] args) {

        // Call any method here for practice

        System.out.println("1. Reverse Order:");
        printReverseOrder(1234);

        System.out.println("2. Count Digits:");
        System.out.println(countDigits(4567));

        System.out.println("3. Sum of Digits:");
        System.out.println(sumDigits(234));

        System.out.println("4. Product of Digits:");
        System.out.println(productDigits(123));

        System.out.println("5. Sum of Factorial Digits:");
        System.out.println(sumFactorialDigits(145));

        System.out.println("6. Reverse Number:");
        System.out.println(reverseNumber(789));

        System.out.println("7. Odd and Even Count:");
        countOddEvenDigits(123456);

        System.out.println("8. Prime Digits:");
        primeDigits(2375);

        System.out.println("9. Palindrome:");
        palindrome(121);

        System.out.println("10. Armstrong:");
        armstrong(153);

        System.out.println("11. Adam:");
        adamNumber(12);

        System.out.println("12. Kaprekar:");
        kaprekarNumber(45);

        System.out.println("13. Happy:");
        happyNumber(19);

        System.out.println("14. Strong:");
        strongNumber(145);

        System.out.println("15. Lucas Series:");
        lucasSeries(6);

        System.out.println("16. Harshad:");
        harshadNumber(18);

        System.out.println("17. Print Digits:");
        printDigitsSpace(1234);

        System.out.println("18. Even and Odd Digits:");
        printEvenOddDigits(326741);

        System.out.println("19. Disarium:");
        disariumNumber(89);

        System.out.println("20. Merge Numbers:");
        System.out.println(mergeNumbers(123, 456));

        System.out.println("21. Phone Number:");
        splitPhoneNumber("9876543210");

        System.out.println("22. Binary:");
        System.out.println(integerToBinary(5));
    }
}
