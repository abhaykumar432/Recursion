import java.util.Scanner;

public class fibonacciNumber {
    public static int fibo(int n){
        if(n<=1) return n;
        return fibo(n-1) + fibo(n-2);//multiple recursion
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the value of n :");
        int n = sc.nextInt();
        System.out.println("fibonacci number is : " + fibo(n));

    }
}
