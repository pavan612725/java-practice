import java.util.Scanner;
public class strongnumber{
    public static void main (String[]args){
    Scanner sc=new Scanner(System.in);
System.out.println("enter  a number:") ;
int n=sc.nextInt();
int temp=n;
int sum=0;
while(temp>0){
    int d=temp%10;
    int fact=1;
    for(int i=1;i<=d;i++){
        fact=fact*i;
    }
        sum=sum+fact;
        temp=temp/10;
    }
    if(n==sum)
        System.out.println("strong  number");
        else
            System.out.println("not a strong number");
        
    
}
}

