public class byuorsellstock {
    public static  int sellorbuystocks(int[]price){
        int buyp=price[0];
        int maxp=0;
        for(int i=0;i<price.length;i++){
            if(buyp>price[i]){
                buyp=price[i];
            }
            maxp=Math.max(maxp,price[i]-buyp);
        }
          return maxp;
        
        }
        public static void main(String[]args){
            int price[]={1,7,8,6,5,4};

            System.out.println(sellorbuystocks(price));



    }
}

 