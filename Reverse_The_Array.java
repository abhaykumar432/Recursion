public class Reverse_The_Array {
   public static void Swap(int[] arr,int i, int j){
       int temp = arr[i];
       arr[i] = arr[j];
       arr[j] = temp;
   }
    public static void reverse(int i ,int[] arr ,int n){
        if(i>=n/2) return;
//        if(i==n) return;
        Swap(arr,i,n-i-1);
        reverse(i+1,arr,n);

    }
    public static void main(String[] args) {
       int[] arr = {1,2,5,7,8};
       int n = arr.length;
       reverse(0,arr,n);
        for (int ele : arr){
            System.out.print(" " + ele);
        }
    }
}
