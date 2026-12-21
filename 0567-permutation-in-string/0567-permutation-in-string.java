class Solution {
    public boolean checkInclusion(String s1, String s2) {
        HashMap<Character,Integer> hm=new HashMap<>();
        HashMap<Character,Integer> hm2=new HashMap<>();
        int l=0;
        int n=s1.length();
        int s=s2.length();
        for(int i=0;i<n;i++){
            hm.put(s1.charAt(i),hm.getOrDefault(s1.charAt(i),0)+1);
        }
        for(int r=0;r<s;r++){
            hm2.put(s2.charAt(r),hm2.getOrDefault(s2.charAt(r),0)+1);
            while(r-l+1>n){
                hm2.put(s2.charAt(l),hm2.get(s2.charAt(l))-1);
                if(hm2.get(s2.charAt(l))==0){
                    hm2.remove(s2.charAt(l));
                }
                l++;
            }
            if(hm2.equals(hm)){
                return true;
            }
        }
        return false;
    }
}