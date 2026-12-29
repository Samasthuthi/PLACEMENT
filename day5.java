

class strings{
    static String twopointer(String s){
        StringBuilder sb = new StringBuilder(s);
        int l=0;
        int r=sb.length()-1;
        while(l<r){
            char temp=sb.charAt(l);
            sb.setCharAt(l,sb.charAt(r));
            sb.setCharAt(r,temp);
            l++;
            r--;
            
        }

        return sb.toString();
    }
    static void frequency(String s){
        int n=s.length();
        boolean visited[]=new boolean[n];
        for(int i=0;i<n;i++){
            if(visited[i]){
                continue;
            }
            int count=1;
            for(int j=i+1;j<n;j++){
                if(s.charAt(i)==s.charAt(j)){
                    count++;
                    visited[j]=true;
                }
            }
            System.out.println(s.charAt(i)+" : "+count);
        }
    }
    static void replce(String s){
        for(int i=0;i<s.length();i++){
            if(s.charAt(i)=='a'|| s.charAt(i)=='e'||s.charAt(i)=='i'||s.charAt(i)=='o'||s.charAt(i)=='u'){
                s=s.replace(s.charAt(i), '$');
            }
        }
        System.out.println(s);
    }

    public static void main(String[] args) {
        String arr[]={"10","20","30","40","50"};
        int sum=0;
        for(int i=0;i<arr.length;i++){
            sum+=Integer.parseInt(arr[i]);
        }
        System.out.println("Sum: " + sum);
        System.out.println(twopointer("Hello"));
        frequency("Hello");
        replce("Hello");
    }
}