import java.util.*;
public class CountChar {
    public static void main(String[] args){
        String str="puneeth";
        Map<Character ,Integer> result= new HashMap<>();
        for(char c:str.toCharArray()){
            result.put(c, result.getOrDefault(c,0)+1);


        }
        for(char key:result.keySet())
        System.out.println(key + "=" + result.get(key));

    }
    
}
