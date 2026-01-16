//Challenge 1: Count Positive, Negative and Zero Elements

package Array;
import java.util.Scanner;

public class Task1 {
	public static void main(String[] args) {
		
		Scanner read=new Scanner(System.in);
		
		//1.Array input From User
		int n=read.nextInt();
		
		//2.Array Declaration
		
		int arr[]=new int[n];
		
		//3.Array reading
		
		for(int i=0;i<n;i++) {
			arr[i]=read.nextInt();
		}
		
		//4.initialize variables
		int p=0,N=0,z=0;
		
	
		//5.condition for +,-;
		
		for(int i=0;i<n;i++) {
			
			if(arr[i]>0) {
				p++;
			}
			else if (arr[i]<0) {
				N++;
			}
			else {
				z++;
			}
		}
		//6.result
		
	System.out.println("Positive:"+p);
	System.out.println("Negative:"+N);
	System.out.println("Zero:"+z);
		
	}

}
