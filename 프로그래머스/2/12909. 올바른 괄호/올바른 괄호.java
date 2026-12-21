import java.util.*;

class Solution {
    boolean solution(String s) {
        Stack<Character> stack = new Stack<>();
        
        for(int i = 0; i < s.length(); i++){
            char c = s.charAt(i);
            
            if(stack.size() == 0 && c == ')'){
                return false;
            }
                
            if(c == '('){
                stack.push(c);
            } else {
                stack.pop();
            }
        }
        
        if(stack.size() != 0) return false;

        return true;
    }
}