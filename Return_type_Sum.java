import org.w3c.dom.ls.LSOutput;

import java.util.Scanner;

public class Return_type_Sum {
        public static int sum1toN(int n){
            if(n==0 || n==1){
                //Base Case
                return n;
            }
            //call and work
            return n+sum1toN(n-1);

        }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Give input Here : ");
        int n = sc.nextInt();
        System.out.println( sum1toN(n));
}}
