import java.util.Scanner;
public class armstrong {
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        System.out.print("enter a no: ");
        int n=sc.nextInt();
        int temp=n;
        int sum=0;
        int count=0;
        while(temp!=0){
            count++;
            temp=temp/10;
        }
        temp=n;
        while(temp!=0){
            int d=temp%10;
            sum+=Math.pow(d,count);
            temp=temp/10;
        }
        if(n==sum){
            System.out.println("Armstrong");

        }else{
            System.out.println("not armstrong");
        }
    }
    
}
