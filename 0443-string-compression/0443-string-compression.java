class Solution {
    public int compress(char[] chars) {
        String result = new String(chars);
        StringBuilder str = new StringBuilder("");
        for(int i=0; i<result.length(); i++) {
            int count = 1;
            while(i < result.length()-1 && result.charAt(i) == result.charAt(i+1)) {
                count++;
                i++;
            }
            
            str.append(result.charAt(i));
            if(count > 1) {
                str.append(count);
            }
            

        }

        for(int i=0; i<str.length(); i++) {
            chars[i] = str.charAt(i);
        }

        return str.length();
    }
}