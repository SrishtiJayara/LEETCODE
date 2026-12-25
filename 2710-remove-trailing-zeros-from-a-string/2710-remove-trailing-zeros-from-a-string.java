class Solution {
    public String removeTrailingZeros(String num) {
        ArrayList<String> list = new ArrayList<>();
        for(int i=0; i<num.length(); i++){
            list.add(String.valueOf(num.charAt(i)));
        }
        for(int i=list.size()-1; i>=0; i--){
            if(list.get(i).equals("0")){
                list.remove(i);
            }
            else{
                break;
            }
        }
        String s = String.join("", list);
        return s;
    }
}