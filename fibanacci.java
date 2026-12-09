import java.util.*;
public class fibanacci {
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);

        int n=sc.nextInt();

        int p=0;
        int c=1;
        int count =2;

        while(count<=n){
            int temp=c;
            c=c+p;
            p=temp;
            count++;
        }
        System.out.println(c);

    }


    }
    

