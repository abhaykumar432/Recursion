import java.util.Scanner;

public class Maze_Problem {
    public static int Maze1(int Rows , int Column , int m , int n){
        if(Rows==m || Column==n) return 1;
        int RightWays = Maze1(Rows , Column+1,m,n);
        int DownWays =  Maze1(Rows+1,Column,m , n);
        return RightWays + DownWays;
    }
    //Two Pointer Variable method
    public static int Maze2(int m , int n){
        if(m==1 || n==1) return 1;
        int RightWays = Maze2(m,n-1);
        int DownWays =  Maze2( m-1 , n);
        return RightWays + DownWays;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        //these m*n are the last point of Matrix
        //Here I am Assuming 3*3 matrix But you can take any matrix
        System.out.println("Enter the Matrix:");
        int n =  sc.nextInt();
        int m = sc.nextInt();
        //System.out.println(Maze1(1,1,m,n));
        System.out.println(Maze2(3,3));

    }
}
