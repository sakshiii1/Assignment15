package Array;

import java.util.Scanner;

class Task2 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        //1.Input array from user
        int n=sc.nextInt();

        //2.Array Declaration
        int[] arr=new int[n];

        //3.Array traversal loop 
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }

        //4.condition for duplicate element
        boolean u=true;
        for(int i=0;i<n;i++){
            for(int j=i+1;j<n;j++){
                if(arr[i]==arr[j]){
                    u=false;
                    break;
                }
            }
        }

        //5.Result
        if(!u){
            System.out.println("YES");
        }else{
            System.out.println("NO");
        }

        sc.close();
    }
}


