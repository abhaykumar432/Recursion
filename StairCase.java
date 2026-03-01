import java.util.Scanner;

public class StairCase {
    public static int stair(int n){
        if(n==1) return 1;
        if(n==2) return 2;
        return stair(n-1) + stair(n-2);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the Number : ");
        int n =  sc.nextInt();
       int number = stair(n);
        System.out.println("Number of ways are : " + number);

    }
}
