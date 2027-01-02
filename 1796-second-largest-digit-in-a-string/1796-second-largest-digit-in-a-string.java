class Solution {
    public int secondHighest(String s) {
        List<Integer> ans = new ArrayList<>();
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i); 
            if(Character.isDigit(ch)) {
                int num = ch-'0';
                ans.add(num);}
        }
         if (ans.size() < 2) return -1;
        int max= Collections.max(ans);
        int smax = Integer.MIN_VALUE;
        for(int ele: ans){
            if(ele>smax && ele<max) smax=ele;
        }
        if(smax==Integer.MIN_VALUE) return -1;
        return smax;
    }
}