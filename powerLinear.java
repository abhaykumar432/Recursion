import java.util.Scanner;

public class powerLinear {
    //power
    public static int power1(int a, int b) {
        if (b == 0) return 1;//base case
        return a * power1(a, b - 1);//work and call
    }
    //logarthimic
    public static int power2(int a, int b) {
       if(b==0) return 1;
       int ans = power2(a,b/2);
       if(b%2==0) return ans*ans;
       return ans*ans*a;
    }


        public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the value of a :");
        int a = sc.nextInt();
        System.out.print("Enter the value of b :");
        int b = sc.nextInt();
        System.out.println(power2(a,b));

    }
}
