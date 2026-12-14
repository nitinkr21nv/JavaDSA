class Solution {
    public static char shift(char ch, char ch1) {
        return (char)(ch + (ch1 - '0'));

    }
    public String replaceDigits(String s) {
        StringBuilder str = new StringBuilder(s);
        for(int i=1; i<s.length(); i=i+2) {
            str.setCharAt(i, shift(s.charAt(i-1), s.charAt(i)));
        }

        return str.toString();
    }
}