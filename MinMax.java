public class MinMax {
    public static void main(String[] args){
        int[] arr={7,2,6,-19,54,60,3};
        int max=Integer.MIN_VALUE;
        int min=Integer.MAX_VALUE;
        for(int num :arr){
            if(num>max){
                max=num;
            }
            else if(num<min){
                min=num;
            }
        }
        System.out.println("max value : " + max);
        System.out.println("min value : " + min);

    }
    
}
