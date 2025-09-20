import java.util.Arrays;

public class countzeroone {
    public static void main(String[] args) {
        int a[]={0,1,0,2,3,4};
        int ones=0;
        int twos=0;
        int zeros=0;
        
        for(int i=0;i<a.length;i++){
            if(a[i]==0){
            zeros++;
        }else if(a[i]==1){
            ones++;
        }
        else if(a[i]==2){
            twos++;
        }
        }
         for(int i=0;i<zeros;i++){
            
            a[i]=0;
         }
         for(int i=zeros;i<zeros+ones;i++){
            a[i]=1;
         }
         for(int i=zeros+ones;i<zeros+ones+twos;i++){
            a[i]=2;
         }
         System.out.println(ones);
         System.out.println(twos);
         System.out.println(zeros);
         System.out.println(Arrays.toString(a));
        }
    
        
    }

