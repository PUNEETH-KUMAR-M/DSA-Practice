public class SecondLarge {
    public static void main(String[] args){
        int[] arr={50,75,18,5,75,5,-20};
        int fMax=Integer.MIN_VALUE;
        int sMax=Integer.MIN_VALUE;
        for(int num:arr){
            if(num>fMax){
                sMax=fMax;
                fMax=num;
            }
            else if(num>sMax && num!=fMax){
                sMax=num;

            }

        }
        System.out.println(sMax);



    }
    
}
