//Challenge 4: Check if Array is Palindrome

package Array;
import java.util.Scanner;

public class Task4 {
    public static void main(String[] args) {

        Scanner read=new Scanner(System.in);

        //Step 1: Array input from user
        int n=read.nextInt();

        //Step 2: Array Declaration
        int[] arr=new int[n];

        //Step 3: Array loop to read elements
        for(int i=0;i<n;i++){
            arr[i]=read.nextInt();
        }

        //Step 4: Check if array is palindrome
        boolean no=true;
        for(int i=0;i<n/2;i++){
            if(arr[i]!=arr[n-1-i]){
                no=false;
                break;
            }
        }

        //Step 5: Result
        if(!no){
            System.out.println("YES");
        }else{
            System.out.println("NO");
        }

        read.close();
    }
}
