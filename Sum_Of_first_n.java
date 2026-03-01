import javax.print.DocFlavor;
import java.util.Scanner;

public class Sum_Of_first_n {
    //paramatrised way
    public static void printSum(int i ,int sum){
        if(i<1) {
            System.out.println("The sum first n number is : " + sum);
            return;
        }
        printSum(i-1,sum+i);

    }
    //functional manner
    public static int printSum_fun(int n){
        if(n==0) return 0;
        return n + printSum_fun(n-1);


    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int sum = 0;
        //printSum(n,sum);
        System.out.println(printSum_fun(n));
        //System.out.println(sum);
    }
}
