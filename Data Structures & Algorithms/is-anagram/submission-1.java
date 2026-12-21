class Solution {
    public boolean isAnagram(String s, String t) {
        if(s.length() != t.length()){
        return false;}

        else{
            char[] ss=s.toLowerCase().toCharArray();
            char[] tt=t.toLowerCase().toCharArray();
            
            Arrays.sort(ss);
            Arrays.sort(tt);

            if(Arrays.equals(ss,tt)){
                return true ;
            }
        }
        return false;
    }
}
