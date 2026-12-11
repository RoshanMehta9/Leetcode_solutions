import java.util.Stack;

class Solution {
    public String removeDuplicates(String s) {
    Stack<Character> st = new Stack<>();
    StringBuilder res = new StringBuilder();
    for(int i=0;i<s.length();i++){
        if(st.isEmpty()){
            st.push(s.charAt(i));
            continue;
        }
    if(st.peek() == s.charAt(i)){
      st.pop();
      continue;
    }
    st.push(s.charAt(i));

    }
    while(!st.isEmpty()){
        char c=st.peek();
        st.pop();
        res.append(c);

    }

        return res.reverse().toString();
    }
}