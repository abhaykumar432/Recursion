import java.util.Scanner;

public class parameterisedSum {
    public static void sum1toN(int n,int s){
        if(n==0){
            //Base Case
            System.out.println(s);
            return;
        }
        //call and work
        sum1toN(n-1,s+n);

    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Give input Here : ");
        int n = sc.nextInt();
        sum1toN(n,0);
    }
}
