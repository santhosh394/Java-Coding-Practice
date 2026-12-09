import java.util.*;

public class arraylist{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        

        ArrayList<Integer>win=new ArrayList<>();
        int n=sc.nextInt();

        for(int i=0;i<n;i++){
            win.add(sc.nextInt());

        }

        int largest=win.get(0);

        for(int i=1;i<win.size();i++){
            if(win.get(i)>largest){
                largest=win.get(i);
            }

        }
        System.out.println(largest);

       

        // for(int i=0;i<win.size();i++){
        //     System.out.println(win.get(i));

        // }
    }
}