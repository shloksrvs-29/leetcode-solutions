class Solution {
    public int countStudents(int[] students, int[] sandwiches) {
        Queue<Integer> st= new ArrayDeque<>();
        Queue<Integer> s= new ArrayDeque<>();

        for (int ele:students)
        {
            st.add(ele);
        }

        for (int ele: sandwiches)
        {
            s.add(ele);
        }

        int count = 0;

        while (!st.isEmpty() && count < st.size()) {
            if (st.peek().equals(s.peek())) {
                st.remove();
                s.remove();
                count = 0;
            } else {
                st.add(st.remove());
                count++;
            }
        }
        return st.size();
    }
}