import java.util.*;
class day7{
    String name;
    int age;
    String department;
    int rollNo;
    int marks[];
    void average(){
        int sum=0;
        for(int i=0;i<marks.length;i++){
            sum+=marks[i];
        }
        float avg=sum/marks.length;
        System.out.println("Average: "+ avg);
    }
    // contructor(default,peramererized,non peramerized,copy)

    // perameterized
    day7(String name,int age){
        this.name=name;// this.name refer the instance variable |name refer the perameter
        this.age=age;
        department="CSE";
    }
    //non peramerterized
    day7(){
        name="swe";
        age=20;
        department="CSE";

    }
    //copy constructor
    day7(day7 std2){
        this.name=std2.name;
        this.age=std2.age;
        this.department=std2.department;


    }
    void display(){
        System.out.println("Name: "+ name);
        System.out.println("Age; "+age);
        System.out.println("Department: "+department);
        System.out.println("RollNO: "+rollNo);
        System.out.println("Marks: "+ Arrays.toString(marks));
    
    }
    public static void main(String[] args) {
        day7 std=new day7();
        std.name="sam";
        std.age=19;
        std.department="CSE";
        std.marks=new int[] {80,75,90,85,95};
        std.display();
        std.average();

        day7 std1=new day7();
        std1.name="ram";
        std1.age=19;
        std1.department="CSE";
        std1.marks=new int[] {80,89,99,95,95};
        std1.display();
        std1.average();

        day7 std2=new day7();
        std2.display();

        day7 std3= new day7("Vino",20);
        std3.display();

        day7 std4=new day7(std2);
        std3.display();



    }

}
class arrayObject{
    
    public static void main(String[] args) {
        day7 std[]=new day7[5];
        Scanner sc=new Scanner(System.in);
        for(int i=0;i<3;i++){
            std[i]=new day7();
            std[i].name=sc.nextLine();
            std[i].age=sc.nextInt();
            sc.nextLine();
            std[i].department=sc.nextLine();
            std[i].rollNo=sc.nextInt();
        }
        for(int i=0;i<3;i++){
            std[i].display();
        }

        
    }
}