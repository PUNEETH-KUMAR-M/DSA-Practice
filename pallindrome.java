public class pallindrome {
    
    public static void main(String[] args){
        String str="madam";
        boolean isPallindrome=true;
        int left=0;
        int right=str.length()-1;
        while(left<right){
            if(str.charAt(left)!=str.charAt(right)){
                isPallindrome=false;
                break;
            }
           left++;
           right--;
        }
        System.out.println(isPallindrome? "Pallindrome":"Not pallindrome");


    }
}
