class Solution {
    public int maxVowels(String s, int k) {
        int count=0; int max=Integer.MIN_VALUE;
        for(int i=0; i<k; i++){
            char c=s.charAt(i);
       if("aeiou".indexOf(c)!=-1){
           count++;
       }
       max=count;}
       for(int i=k; i<s.length(); i++){
           char nc=s.charAt(i);
        
            if("aeiou".indexOf(nc)!=-1){
           count++;
       }
       char oc=s.charAt(i-k);
       if("aeiou".indexOf(oc)!=-1){count--;
           
       }
       max=Math.max(count,max);
       }
          return max;
    }
}