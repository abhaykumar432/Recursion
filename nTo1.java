import java.util.Scanner;
class reverseNum{
    static int r ;
    public static void print(int n){
        if(n==0) return;//break condition
        System.out.println(n);
        print(n-1);}
    //this method is called Two Variable method
    public static void increasing(int s,int r){
        if(s>r) return;//break  condition
        System.out.println(s);
        increasing(s+1,r);}

}


public class nTo1 {
    public static void main(String[] args){
        //funtion to print number from n To 1


        Scanner sc = new Scanner(System.in);
        System.out.print("Enter any number :");
         int r = sc.nextInt();
      //  System.out.println("reverse of a number :");
       // reverseNum.print(r);
        System.out.println("printing 1 to n : ");
        reverseNum.increasing(1,r);

    }
}
