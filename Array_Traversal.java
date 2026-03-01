public class Array_Traversal {
    public static void print(int i,int[] arr){
        if(i== arr.length) return;
        System.out.println(arr[i]+" ");
        print(i+1,arr);

    }
    public static void main(String[] args) {
        int[] arr = {1,24,45,78,98,99,94,75};
        int n = arr.length;
        print(0,arr);

    }
}
