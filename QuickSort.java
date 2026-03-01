import java.util.ArrayList;
import java.util.Arrays;

public class QuickSort {
    public static void swap(int[] arr,int x, int y){
        int temp = arr[x];
        arr[x]= arr[y];
        arr[y] = temp;
    }
    public static int partition(int[] arr, int l, int h){
        int pivot = arr[l];
        int i = l;
        int j = h;
        while(i<j){
            if(arr[i]<pivot){
                i++;
            }
            if(arr[j]>pivot){
                j--;
            }
        }
        swap(arr,l,j);
        return j;
    }
    public static void QuickSort(int[] arr, int l,int h){
        if(l<h){
            int j = partition(arr,l,h);
            QuickSort(arr,l,j);
            QuickSort(arr,j+1,h);
        }
    }
    public static void main(String[] args) {
        int[] arr = {2,3,4,1,9,8,7};
        QuickSort(arr,0,arr.length-1);
        for(int x : arr){
            System.out.println(x );
        }
    }
}
