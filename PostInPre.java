import java.util.Scanner;

public class PostInPre {
    public static void pip(int n){
        if(n==0) return;
        System.out.println("pre " + n);
        pip(n-1);
        System.out.println(" in " +n);
        pip(n-1);
        System.out.println("post " + n);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number :");
        int n = sc.nextInt();
        pip(5);


    }
}
