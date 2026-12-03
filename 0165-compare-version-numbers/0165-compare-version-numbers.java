
class Solution {
    public int compareVersion(String version1, String version2) {
        StringBuilder a = new StringBuilder();
        StringBuilder b = new StringBuilder();

        int i = 0, j = 0;

        while(i < version1.length() || j < version2.length()) {

            a.setLength(0);
            b.setLength(0);

            while(i < version1.length() && version1.charAt(i) != '.') {
                a.append(version1.charAt(i));
                i++;
            }

            while(j < version2.length() && version2.charAt(j) != '.') {
                b.append(version2.charAt(j));
                j++;
            }

            int x = 0, y = 0;
            if(a.length() != 0) {
                x = Integer.parseInt(a.toString());
            }
            if(b.length() != 0) {
                y = Integer.parseInt(b.toString());
            }
            if(x > y) return 1;
            if(x < y) return -1;
            i++;
            j++;
        }
        return 0;
    }
}
