

public class leapyear {
    public static void main(String[]args){
        int year=2000;

        if((year%4==0)&&(year%100!=0)||(year%400==0)){
            System.out.println("it is leapyear");
        }else{
            System.out.println("it is not leapyear");
        }
    }
    
}
