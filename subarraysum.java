public class subarraysum {
    public static void main(String[] args) {
        int[]arr={-2,-3,2,3,5,1,-12,5};
        int n=arr.length;
        int max=Integer.MIN_VALUE;
        int sum=0;
        for(int i=0;i<n;i++){
         sum= sum+arr[i];
            for(int j=0;j<n;i++){
                if(max<sum){
                    max=sum;
                }
                
            }
            
        }
        System.out.println(max);
        
    }
}
