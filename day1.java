class Basic{
    static void maximum(int a,int b,int c ,int d){
        int max=(a>b)&&(a>c)&&(a>d)?a:((b>c)&&(b>d))?b:((c>d))?c:d;
        System.out.println("Maximum: " + max);
    }
    static void checker(int a){
        if(a>0){
            System.out.println("Positive");

        }
        else if(a<0){
            System.out.println("Negative");
        }
        else{
            System.out.println("Zero");
        }
    }
    static void alphabet(char a){
        if((a>='a' && a<='z') || (a>='A' && a<='Z')){
            System.out.println("Alphabet");
        }
        else{
            System.out.println("Not an Alphabet");
        }
    }
    static void swap(int a,int b){
        int temp=a;
        a=b;
        b=temp;
        System.out.println("a"+ a +"b"+ b );

    }
    static void oddeven(int a){
        if(a%2==0){
            System.out.println("Even");
        
        }
        else{
            System.out.println("Odd");
        }
    }
    static void triangle(int a,int b,int c){
        if((a+b>c) && (b+c>a) && (c+a>b)){
            System.out.println("Valid Triangle");
        }
        else{
            System.out.println("Invalid Triangle");
        }
    }
    static void day(int a){
        switch(a){
            case 1:
                System.out.println("Monday");
                break;
            case 2:
                System.out.println("Tuesday");
                break;  
            case 3:
                System.out.println("Wednesday");
                break;
            case 4:
                System.out.println("Thursday");
                break;
            case 5:
                System.out.println("Friday");
                break;
            case 6:
                System.out.println("Saturday"); 
                break;
            case 7:
                System.out.println("Sunday");   
                break;
            default:
                System.out.println("Invalid Day");
                break;
        }
       
    }
    static void leep(int year){
        if(year%400==0 || year%4==0 && year%100!=0){
            System.out.println("Leap Year");
        }
        else{
            System.out.println("Not a Leap Year");
        }
    }
    static void datevalid(int d,int m,int y){
        if((d>0 &&d<=31 ) && (m>0 && m<=12)&& (y>0)){
            System.out.println("Valid Date");
        }
        else{
            System.out.println("Invalid Date");
        }
    }

    public static void main(String[] args){
        maximum(10,20,30,40);
        checker(5);
        checker(-3);
        checker(0);
        alphabet('a');
        alphabet('Z');
        alphabet('5');
        swap(10, 20);
        oddeven(4);
        oddeven(15);
        triangle(3, 4, 5);
        day(4);
        leep(2020);
        datevalid(23,4,2026);
     }
}