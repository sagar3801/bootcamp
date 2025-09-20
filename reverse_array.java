public class reverse_array{
    public static void main(String args[]){
        int []arr={1,2,3,4};
        int []temp=new int[arr.length];
        int n=arr.length;
       for(int i=0;i<n;i++){
        temp[i]=arr[n-i-1];

       }
       for(int i=0;i<n;i++){
        
        System.out.println(temp[i]+" ");
    }
   
    
}
}

    