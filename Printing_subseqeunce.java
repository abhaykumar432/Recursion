import java.util.ArrayList;
import java.util.Scanner;

public class Printing_subseqeunce {
    static Boolean found = false;
    //Printing SubSequence whose sum is equal to K
    //counting the number of subsequnce whose sum =k;9
    public static int print_Sum_Of_Subsequence(int i,int s,int sum,int[] arr,int n){
        if(i==n){
            if(s==sum) return 1;
           else return 0;
        }
      // ans.add(arr[i]);// put arr[i] into subsequence
        s+=arr[i];
        //pick
       int l =  print_Sum_Of_Subsequence(i+1,s,sum,arr,n);//take
       // ans.remove(ans.size()-1);//ArrayList.remove(int index) removes the element at the given index, not the value.
        s-=arr[i];
        //not pick
      int r =  print_Sum_Of_Subsequence(i+1,s,sum,arr,n);//not take9
        return l+r;

    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] arr = {1,2,1};
        int n = arr.length;
      //  System.out.println("Enter the sum:");
        int target = 3;
       // ArrayList<Integer> ans = new ArrayList<>();
        System.out.print("number of count:");
        System.out.println(( print_Sum_Of_Subsequence(0,0,target,arr,n)));
//        if(!found){
//            System.out.println("Plz Enter the Sum, if possible in the list");
//        }
    }
}
