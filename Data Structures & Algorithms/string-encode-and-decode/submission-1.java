class Solution {

    public String encode(List<String> strs) {
StringBuilder sb = new StringBuilder();
        for (String s : strs) {
            sb.append(s.length()).append('#').append(s);
        }
        return sb.toString();

    }

    public List<String> decode(String s) {
List<String> res = new ArrayList<>();
        int i = 0;
        while (i < s.length()) {
            int j = i;
            while (s.charAt(j) != '#') j++;                 // find '#' after the length
            int len = Integer.parseInt(s.substring(i, j));  // the length
            res.add(s.substring(j + 1, j + 1 + len));       // take exactly len chars
            i = j + 1 + len;                                // move to next length
        }
        return res;
    }
}
