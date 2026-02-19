public class star {
    public static void main(String[]args){
        int n=5;
        int i=0;
        for(i=1;i<=n;i++){
            for(int j=1;j<=5-i;j++){
                System.out.print(" ");
            }
            for(int k=1;k<=i;k++){
                System.out.print("0");
            }
            System.out.println();
        }
    }
}
