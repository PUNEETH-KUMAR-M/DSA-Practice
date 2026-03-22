public class Rev {
    public static void main(String[] args){
        String str="hello world";
        String[] str1=str.split(" ");
        StringBuilder sb= new StringBuilder();
        for(int i=str1.length-1; i>=0; i--){
            sb.append(str1[i]).append(" ");


        }
        System.out.println(sb.toString());
        
    }
                
    
}
