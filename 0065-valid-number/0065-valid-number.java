class Solution {
    public boolean isNumber(String s) {
        boolean seenDigit = false;
        boolean seenDot = false;
        boolean seenExp = false;

        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);

            if (Character.isDigit(c)) {
                seenDigit = true;
            } else if (c == '+' || c == '-') {
                // Sign is valid only at the start or right after 'e'/'E'
                if (i > 0 && s.charAt(i - 1) != 'e' && s.charAt(i - 1) != 'E') {
                    return false;
                }
            } else if (c == '.') {
                // Only one dot allowed, and never inside/after the exponent
                if (seenDot || seenExp) {
                    return false;
                }
                seenDot = true;
            } else if (c == 'e' || c == 'E') {
                // Exponent must appear once and only after at least one digit
                if (seenExp || !seenDigit) {
                    return false;
                }
                seenExp = true;
                // Reset seenDigit because the exponent needs its own integer digits
                seenDigit = false;
            } else {
                // Any other letter or symbol is invalid
                return false;
            }
        }

        return seenDigit;
    }
}