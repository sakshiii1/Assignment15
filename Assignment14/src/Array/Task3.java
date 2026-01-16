//Challenge 3: Count Elements Greater Than First Element

package Array;
import java.util.Scanner;

public class Task3 {
	public static void main(String[] args) {
		Scanner read=new Scanner(System.in);
		
		//1.Array Input from User
		int n=read.nextInt();
		
		//2.Array Declaration
		int[] arr=new int[n];
		
		//3.Array Traversal
        for (int i=0;i<n;i++) {
        	arr[i]=read.nextInt();
        	}
        
        //4.Store first element of array
        int f1=arr[0];
        int count=0;
        
        //5.logic fpr greater element
        for(int i=1;i<n;i++){
            if(arr[i]>f1){
                count++;
            }
        }
        
        //6.Result
        System.out.println(count);

        read.close();
        
        
        
        
        
	}   
	}
        
      
