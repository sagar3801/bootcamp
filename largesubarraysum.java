public class largesubarraysum {
    public static void main(String[] args) {
        int[]arr={-2,-3,2,3,5,1,-12,5};
        int n=arr.length;
        int maxsum=Integer.MIN_VALUE;
        int sum=0;
        for(int i=0;i<n;i++){
            sum=sum+arr[i];
            if(maxsum<sum){
                maxsum=sum;
            }
            if(sum<0){
                sum=0;
            }
        }
        System.out.println( "max sub array sum is"  +" "+ maxsum);
    }
}
