import java.util.Scanner;

public class printIncreasingAfterCall {
    public static void print(int n){
        if(n==0) return;//base condition
      //  System.out.println(n);//work
        print(n-1);//call4
        System.out.println(n);//work



    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        //print Increasing After Call
        System.out.print("Enter any number :");
        int n = sc.nextInt();
        print(n);



    }
}
