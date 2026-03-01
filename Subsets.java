import java.util.ArrayList;
import java.util.Scanner;

public class Subsets {
  static ArrayList<String> arr = new ArrayList<>();
    public static void printSubsets(int i,String s ,String ans){//here i is the indices and ans is empty string in which we put our new string
        if(i==s.length()){
            arr.add(ans);
            return;
        }
        char ch = s.charAt(i);
        printSubsets(i+1,s,ch+ans);//Take
        printSubsets(i+1,s,ans);//not take
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.next();
        printSubsets(0,s,"");
       System.out.println(arr);//printing the arraylist
       // System.out.println("print the number of arrays" + arr.);

    }
}
