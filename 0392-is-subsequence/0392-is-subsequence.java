class Solution {
    public boolean isSubsequence(String s, String t) {

        int index = 0;
        int n = t.length();
        char[] subLettres = s.toCharArray();
        char[] lettres = t.toCharArray();
        if(0==s.length()){return true;}
        for(int i =0;i<n;i++)
        {
            if(lettres[i]==subLettres[index])
            {
                index++;
                if(index==s.length()){return true;}
            }
            //System.out.println(index);

        }
        return false;
        
    }
}