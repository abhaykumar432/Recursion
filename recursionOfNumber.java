import java.util.Scanner;
class rec{
    public int fact(int n){
        if(n==1 || n==0) return 1;
        return n*fact(n-1);
    }
}

public class recursionOfNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter any value :");
        int n = sc.nextInt();//taking input
        rec r = new rec();
        System.out.print("factorial of a number is :" + r.fact(n));

    }
}
