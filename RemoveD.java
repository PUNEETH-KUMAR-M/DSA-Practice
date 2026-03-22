import java.util.*;
class RemoveD {
public static void main(String[] args){
    String str="puneeth";
    LinkedHashSet<Character> set=new LinkedHashSet<>();
    for(char c:str.toCharArray()){
        set.add(c);
    }
    StringBuilder result=new StringBuilder();
    for(char ch:set){
        result.append(ch);
    }

    System.out.println(result.toString());
    

}
}