class Solution {
    public int titleToNumber(String columnTitle) {
        int a=0;
        for(int i=columnTitle.length()-1;i>=0;i--){
            int num = columnTitle.charAt(i) - 'A' + 1;
            a = (int)(a + num * Math.pow(26, columnTitle.length()-1-i));
        }
        return a;
    }
}