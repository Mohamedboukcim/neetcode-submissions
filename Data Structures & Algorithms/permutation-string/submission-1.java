class Solution {
    public boolean checkInclusion(String s1, String s2) {
        int k = s1.length();
        int n = s2.length();
        StringBuilder sb = new StringBuilder(k);
        char[] l1 = s1.toCharArray();
        Arrays.sort(l1);
        String s_1 = new String(l1);

        for(int i=0; i<=n-k; i++){
            sb.setLength(0);
            for(int j=0; j<k; j++){
                sb.append(s2.charAt(i+j));
            }
            char[] chars = sb.toString().toCharArray();
            Arrays.sort(chars);
            String s_b = new String(chars);
            if(s_1.equals(s_b)){
                return true;
            }
        }
        return false;
    }
}
