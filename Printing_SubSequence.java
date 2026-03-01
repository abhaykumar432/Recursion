import java.util.ArrayList;

public class Printing_SubSequence {
    public static void printSubsequence(int[] arr,int i,ArrayList<Integer> ans,int n){
        if(i>=n){
            System.out.println(ans);
            return;
        }
        //take or pick up the particular index into the sequence
        ans.add(arr[i]);
        printSubsequence(arr,i+1,ans,n);
        //Backtracking : remove the last added element
        ans.remove(ans.size()-1);
//not - take or pick up the particular index into the sequence
        printSubsequence(arr,i+1,ans,n);

//        At start: current = []
//
//        Include 3:
//        current = [3]
//
//        Include 1:
//        current = [3, 1]
//
//        Include 2:
//        current = [3, 1, 2] → print/store it
//
//        Now backtrack:
//        current.remove(current.size() - 1);
//        removes last element → current = [3, 1]
//
//        Exclude 2:
//        Explore subsequences like [3, 1]
//

    }
    public static void main(String[] args) {
        int[] arr = {3,1,2};
        int n = 3;
        System.out.println("Printing the subsequnce: ");
        printSubsequence(arr, 0, new ArrayList<>(),n);
}}
