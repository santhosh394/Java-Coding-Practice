import java.util.*;

public class max {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
       int n=sc.nextInt();
        int[]arr=new int[n];

        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }

        int highest=arr[0];
        int second=Integer.MIN_VALUE;

        for(int i=1;i<n;i++){
            if(arr[i]>highest){
              highest=arr[i];
              second=highest;
              
              

                
            }
        }
        System.out.println(second);
        


    }
    
}
