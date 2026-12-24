class Solution {
    public int prefixCount(String[] words, String pref) {
        int count=0;
        for(int i=0;i<words.length;i++){
            String a=words[i];
            boolean ans=true;
             if(a.length()<pref.length()){
                continue;
            }
            for(int j=0;j<pref.length();j++){
                if(a.charAt(j)!=pref.charAt(j)){
                    ans=false;
                    break;
                }
            }
            if(ans==true){
                count++;
            }
        }
        return count;
    }
}