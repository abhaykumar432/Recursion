public class Practice {
    public static void print(int n,int m){
        if(n==m){
            return;
        }
        System.out.println(n);
        print(n+1,m);
        System.out.println(n);

    }
    public void myName(String s){
        System.out.println("My name is :"+s);
    }
    public static void main(String[] args) {
        print(1,5);
        String s = "Abhay";
        Practice p = new Practice();
        p.myName(s);
    }
}
