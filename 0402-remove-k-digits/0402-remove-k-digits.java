class Solution {
    public String removeKdigits(String num, int k) {
        int n = num.length();
        if (k >= n) {
            return "0";
        }

        StringBuilder stack = new StringBuilder();

        for (int i = 0; i < n; i++) {
            char c = num.charAt(i);
            while (stack.length() > 0 && k > 0 && stack.charAt(stack.length() - 1) > c) {
                stack.deleteCharAt(stack.length() - 1);
                k--;
            }
            stack.append(c);
        }

        if (k > 0) {
            stack.setLength(stack.length() - k);
        }

        int idx = 0;
        while (idx < stack.length() && stack.charAt(idx) == '0') {
            idx++;
        }

        String result = stack.substring(idx);
        return result.isEmpty() ? "0" : result;
    }
}