import java.util.Arrays;
public class allnegativeonesie {
    public static void main(String []args){
        int arr[]={-1,3,-3,6,-6,4,-4,8,-8,10};
        int left=0;
        int right=arr.length-1;
        while(left<right){
            while(arr[left]<0) left++;
            while(arr[right]>0) right--
            ;
            if(left>=right)break;
            int temp=arr[left];
            arr[left]= arr[right];
            arr[right]=temp;
        }
        System.out.println(Arrays.toString(arr));
    }
    
}
