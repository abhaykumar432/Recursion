import java.util.Scanner;

public class HCF {
//    Example:DRY RUN
//
//    HCF(21, 13) → (21 % 13, 13) → (8, 13)
//
//    HCF(13, 8) → (5, 8)
//
//    HCF(8, 5) → (3, 5)
//
//    HCF(5, 3) → (2, 3)
//
//    HCF(3, 2) → (1, 2)
//
//    HCF(2, 1) → (0, 1) ✅ done
//
//    That took many steps compared to random numbers.
    public static int hcf(int a,int b){
        //base case
        if(b%a==0) return a;
        return hcf(b%a,a);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a:");
        int a = sc.nextInt();
        System.out.print("Enter b:");
        int b = sc.nextInt();
        int gcd = hcf(a,b);
        System.out.print("HCF of two numbers are:");
        System.out.println(gcd);

    }
}
