import java.util.Scanner;
public class happynumber {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter a number:");
        int n=sc.nextInt();
        while(n!=1&&n!=4){
            int sum=0;
            while(n>0){
                int digits=n%10;
                sum=sum+digits*digits;
                n=n/10; 
                       }
                n=sum;

        }
        if(n==1){
            System.out.println("happy number");

        }
        else{
            System.out.println("not a nappy number");
        }
    }
    
}
