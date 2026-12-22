class Solution {
    public boolean isPalindrome(String s) {
         StringBuilder check = new StringBuilder();

        for (char c : s.toCharArray()) {
            if (Character.isLetterOrDigit(c)) {
                check.append(Character.toLowerCase(c));
            }
        }

        String rev = new StringBuilder(check).reverse().toString();

        return check.toString().equals(rev);
    }
}
