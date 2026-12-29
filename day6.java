
import java.util.regex.Matcher;
import java.util.regex.Pattern;

class Day6 {
    static void convertion(String s){
        String result="";
        for(int i=0;i<s.length();i++){
            int val=(int)s.charAt(i);
            if(val>=65 && val<=90){
                int t=val+32;
                result+=(char)t;
            }else if(val>=97 &&val<=122){
                int t= val-32;
                result+=(char)t;
                
            }
        }
        System.out.println(result);

    }
    static void sentcount(String s){
        String str[] =s.split(" ");
        System.err.println(str.length);
    }
    static void distrint(String s){
        String result="";
        for (int i = 0; i < s.length(); i++) {

            char ch = s.charAt(i);

            if (result.indexOf(ch) == -1) {
                result += ch;
            }
        }

        System.out.println(result);
    }
    static void rotation(String s,String s1){
        String s3=s1+s1;
        System.out.println(s3.contains(s));
    }
    static void pattern(){
        /*Pattern p=Pattern.compile("^[a-zA-z0-9]+@[a-z]+\\.[a-z]{2,}$");
        Matcher m=p.matcher("Hello123java456");
        while(m.find()){
            System.out.println(m.group());
        }*/


       /*String regex="[a-zA-Z]*";
       Pattern p=Pattern.compile(regex);
       Matcher m=p.matcher("1234hello");
       while(m.find()){
        System.out.println(m.group());
       }
       */

       /*String s="9597644254";
       boolean b=s.matches("^[6-9]\\d{9}$");
       System.out.println(b);

        String regex="[0-9]*";
        Pattern p=Pattern.compile(regex);
        Matcher m=p.matcher("1234hello");
        while(m.find()){
            System.out.println(m.group());
        }*/

        //Count the number of digits in a String

        /*String t="text.123";
        Pattern p=Pattern.compile("\\d");// //d+-consecutive count; // //s-spl symbol skip statement

        Matcher m=p.matcher(t);
        int c=0;
        while(m.find()){
            c++;
        }
        System.out.println(c);
        */
       /*String t="text.123";
        Pattern p=Pattern.compile("[a-zA-Z]");

        Matcher m=p.matcher(t);
        int c=0;
        while(m.find()){
            c++;
        }
        System.out.println(c);
        */
       // Count special characters in a String
       String t="text.123";
        Pattern p=Pattern.compile("[a-zA-Z0-9]//s");// //d-consecutive count; // //s-spl symbol skip statement

        Matcher m=p.matcher(t);
        int c=0;
        while(m.find()){
            c++;
        }
        System.out.println(c);


    }
    public static void main(String[] args) {
        StringBuilder sb=new StringBuilder("java");
        int count=5;
        System.out.println(sb);
        System.out.println(sb.append("programming"));
        System.out.println(sb.insert(4," "));
        System.out.println(sb.reverse());
        System.out.println(sb.delete(0,4));
        System.out.println(sb.repeat(" hello", count));
        System.out.println(sb.contains());

        convertion("HeLlo");
        sentcount("hello world java");
        distrint("javaprogram");
        rotation("aabb", "baab");

        String t="text.123";
        Pattern p=Pattern.compile("//s");// //d-consecutive count; // //s-spl symbol skip statement

        Matcher m=p.matcher(t);
        int c=0;
        while(m.find()){
            c++;
        }
        System.out.println(c);
        
        
    }

}