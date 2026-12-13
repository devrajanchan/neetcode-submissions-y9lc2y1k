class Solution {
    public boolean checkValidString(String s) {
        Stack<Integer> st = new Stack<>();
        Stack<Integer> l = new Stack<>();
        for(int i=0;i<s.length();i++)
        {
            if(s.charAt(i)=='(')
            {
                l.push(i);
            }
            if(s.charAt(i)=='*')
            {
                st.push(i);
            }
            if(s.charAt(i)==')' && !l.isEmpty())
            {
                l.pop();
            }
            else if(s.charAt(i)==')' && l.isEmpty() && !st.isEmpty())
            {
                st.pop();
            }
            else if(s.charAt(i)==')' && l.isEmpty() && st.isEmpty())
            {
                return false;
            }

        }
        while(!l.isEmpty() && !st.isEmpty())
        {
            if(st.peek()>l.peek())
            {
                st.pop();
                l.pop();
            }
            else return false;
        }
        return l.isEmpty();

    }
}
