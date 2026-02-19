public class twosum{
    public static void main(String[] args){
        
        int[] nums={2,8,9,11};
        int target=13;
        for(int i=0;i<nums.length;i++){
            for(int j=i+1;j<nums.length;j++){
                if(nums[i]+nums[j]==target){
                System.out.println("indices:"+i+","+j);
            
            return;
            }
        }
    }
    System.out.println("no pair found");
}
}