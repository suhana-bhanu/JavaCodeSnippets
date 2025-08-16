import java.util.*;
class ValidParentheses {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        String s=sc.nextLine();
        Stack<Character> st=new Stack<>();
        for(char c: s.toCharArray()){
            if("({[".indexOf(c)>=0) st.push(c);
            else{
                if(st.isEmpty() || 
                   (c==')' && st.pop()!='(') ||
                   (c==']' && st.pop()!='[') ||
                   (c=='}' && st.pop()!='{')){
                    System.out.println("Not Balanced");
                    return;
                }
            }
        }
        System.out.println(st.isEmpty()?"Balanced":"Not Balanced");
    }
}
