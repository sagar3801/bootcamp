 class duplicate{
    public static void main(String[] args) {
        int arr []={1,3,2,3,4,5};
        int result=0;
        for(int i=0;i<arr.length;i++){
            result=result^arr[i];
        }
        for(int i=0;i<arr.length;i++){
            result=result^i;
        }
        System.err.println(result);
    }
 }