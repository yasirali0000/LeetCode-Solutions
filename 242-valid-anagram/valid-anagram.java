class Solution {
    public boolean isAnagram(String s, String t) {
        int n1 = s.length();
        int n2 = t.length();
        if(n1!=n2) return false;
        char[] x = s.toCharArray();
        Arrays.sort(x);
        String s1 = new String(x);
        char[] y = t.toCharArray();
        Arrays.sort(y);
        String s2 = new String(y);
        for(int i=0;i<n1;i++) {
            if(s1.charAt(i)!=s2.charAt(i)) return false;
        }
        return true;
    }
}